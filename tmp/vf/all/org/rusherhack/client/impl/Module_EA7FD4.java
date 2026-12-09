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
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_EA7FD4 extends ToggleableModule {
   private final BooleanSetting ԛ;
   private final BooleanSetting ř;
   private boolean Ӄ;
   private static final long a = C_D10D50.a(-6375985517435615951L, 4325208146815280328L, MethodHandles.lookup().lookupClass()).a(118024464181834L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[63];
   private static final String[] g = new String[63];

   public Module_EA7FD4() {
      long var1 = a ^ 8399657463474L;
      short var10005 = 26966;
      long var10006 = 7543251715035621045L ^ var1;
      short var11 = 393;
      long var10007 = 2578483285100170857L ^ var1;
      String var12 = C_1DE792.Ǥ("Jumps when on the edge of blocks");
      var10007 = 7365689472724336449L;
      super("Parkour", var12, ModuleCategory.MOVEMENT);
      short var13 = 21956;
      var10007 = 6620028718691506720L ^ var1;
      var10007 = 7366779078409099205L;
      short var21 = 6379;
      long var10008 = 3927734966895712014L ^ var1;
      var10008 = 7365891887433743098L;
      String var22 = C_1DE792.Ǥ("<enc:255d68d5>");
      int var27 = 2 ^ 3;
      int var10010 = 2 ^ 3;
      long var10009 = 7367162223576804449L;
      this.ԛ = new BooleanSetting("OnlySprinting", var22, Boolean.valueOf((boolean)var27));
      var10005 = 31754;
      var10006 = 6727380841545462763L ^ var1;
      var10006 = 7366779078409099205L;
      short var16 = 2632;
      var10007 = 344191787953259946L ^ var1;
      var10007 = 7365891887433743098L;
      String var17 = C_1DE792.Ǥ("<enc:2cca15d8>");
      int var25 = 5 >> 2;
      int var29 = 5 >> 2;
      var10008 = 7367162223576804449L;
      this.ř = new BooleanSetting("Slabs", var17, Boolean.valueOf((boolean)var25));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 3 ^ 3;
      int var7 = 1;
      long var8 = 7367336392553302522L;
      var10001[var10003] = this.ԛ;
      var10003 = 3 & 5;
      var7 = 3 & 5;
      long var10 = 7366950869599591268L;
      var10001[var10003] = this.ř;
      d<"Ì">(this, var10001, 7366507622822367214L, var1);
   }

   @Subscribe
   private void ʤ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_EA7FD4.a J
      // 03: ldc2_w 57283905804344
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5815467483150270890
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 5815214391779375325
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_EA7FD4.Ӄ Z
      // 21: aload 4
      // 23: ifnull 68
      // 26: ifeq d8
      // 29: goto 39
      // 2c: ldc2_w 5814611326103628002
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 5815337686196600688
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/Module_EA7FD4.ԛ Lorg/rusherhack/core/setting/BooleanSetting;
      // 43: ldc2_w 5814902730705731332
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c: checkcast java/lang/Boolean
      // 4f: ldc2_w 5814415183424847715
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 58: goto 68
      // 5b: ldc2_w 5814611326103628002
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: checkcast net/minecraft/class_151
      // 64: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67: athrow
      // 68: aload 4
      // 6a: ifnull ab
      // 6d: ifeq ae
      // 70: goto 80
      // 73: ldc2_w 5814611326103628002
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: ldc2_w 5815490003812246516
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 89: ldc2_w 5814820566185975120
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 92: ldc2_w 5815966281186827468
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual net/minecraft/class_1297.method_5624 ()Z
      // 9b: goto ab
      // 9e: ldc2_w 5814611326103628002
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: checkcast net/minecraft/class_151
      // a7: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa: athrow
      // ab: ifeq d8
      // ae: aload 0
      // af: ldc2_w 5815731993642735830
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // b8: bipush 2
      // b9: bipush 3
      // ba: ixor
      // bb: dup
      // bc: dup
      // bd: pop2
      // be: ldc2_w 5814196009547519941
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.jump (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // c7: pop
      // c8: goto d8
      // cb: ldc2_w 5814611326103628002
      // ce: lload 2
      // cf: pop2
      // d0: pop2
      // d1: checkcast net/minecraft/class_151
      // d4: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d7: athrow
      // d8: return
   }

   @Subscribe(
      priority = -50
   )
   public void Ѱ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_EA7FD4.a J
      // 003: ldc2_w 51193511662264
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 11
      // 00b: ldc2_w -2723364634046674134
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: aload 11
      // 016: bipush 3
      // 017: bipush 4
      // 018: iand
      // 019: bipush 1
      // 01a: dup
      // 01b: pop2
      // 01c: ldc2_w -2723604394393783715
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: putfield org/rusherhack/client/impl/Module_EA7FD4.Ӄ Z
      // 025: astore 4
      // 027: ldc2_w -2723305795141179020
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: ldc2_w -2723975284575561776
      // 033: lload 2
      // 034: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w -2723699231699723839
      // 03c: lload 2
      // 03d: invokedynamic Ì (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 4
      // 044: ifnull 076
      // 047: ifeq 08e
      // 04a: goto 05a
      // 04d: ldc2_w -2724188870939368862
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: aload 1
      // 05b: ldc2_w -2723242833202941605
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 064: dconst_0
      // 065: dcmpl
      // 066: goto 076
      // 069: ldc2_w -2724188870939368862
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast net/minecraft/class_151
      // 072: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 075: athrow
      // 076: aload 4
      // 078: ifnull 0af
      // 07b: ifle 08f
      // 07e: goto 08e
      // 081: ldc2_w -2724188870939368862
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: return
      // 08f: aload 11
      // 091: ldc2_w -2722843907716569234
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: getfield org/rusherhack/client/impl/Module_EA7FD4.ř Lorg/rusherhack/core/setting/BooleanSetting;
      // 09a: ldc2_w -2723915059051793020
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a3: checkcast java/lang/Boolean
      // 0a6: ldc2_w -2724421194397485597
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0af: ifeq 0c5
      // 0b2: ldc2_w -0.5
      // 0b5: goto 0c8
      // 0b8: ldc2_w -2724188870939368862
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: ldc2_w -1.0
      // 0c8: dstore 5
      // 0ca: aload 11
      // 0cc: aload 1
      // 0cd: dup
      // 0ce: ldc2_w -2723420250282494042
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 0d7: dstore 7
      // 0d9: ldc2_w -2722444886907567256
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 0e2: dstore 9
      // 0e4: aload 11
      // 0e6: ldc2_w -2724259917405468024
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getstatic org/rusherhack/client/impl/Module_E15C8D.Ř Lorg/rusherhack/client/impl/Module_E15C8D;
      // 0ef: ldc2_w -2723305795141179020
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f8: ldc2_w -2723975284575561776
      // 0fb: lload 2
      // 0fc: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: dload 7
      // 103: dload 5
      // 105: dload 9
      // 107: ldc2_w -2722560472145269677
      // 10a: lload 2
      // 10b: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w -2723604394393783715
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: putfield org/rusherhack/client/impl/Module_EA7FD4.Ӄ Z
      // 119: ldc2_w -2723604394393783715
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: getfield org/rusherhack/client/impl/Module_EA7FD4.Ӄ Z
      // 122: ifne 267
      // 125: ldc2_w -2723305795141179020
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12e: ldc2_w -2723975284575561776
      // 131: lload 2
      // 132: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w -2724146824087085008
      // 13a: lload 2
      // 13b: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: new net/minecraft/class_243
      // 143: dup
      // 144: dload 7
      // 146: dconst_0
      // 147: dload 9
      // 149: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 14c: ldc2_w -2723305795141179020
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 155: ldc2_w -2723975284575561776
      // 158: lload 2
      // 159: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: bipush 3
      // 15f: bipush 1
      // 160: ishr
      // 161: dup
      // 162: dup
      // 163: pop2
      // 164: ldc2_w -2722687625837659354
      // 167: lload 2
      // 168: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: astore 1
      // 16e: ldc2_w -2723305795141179020
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 177: ldc2_w -2723975284575561776
      // 17a: lload 2
      // 17b: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w -2723659471913000601
      // 183: lload 2
      // 184: invokedynamic Ì (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: fstore 0
      // 18a: aload 1
      // 18b: dload 7
      // 18d: aload 4
      // 18f: ifnull 1ba
      // 192: dconst_0
      // 193: dcmpl
      // 194: fload 0
      // 195: swap
      // 196: ifle 1bd
      // 199: goto 1a9
      // 19c: ldc2_w -2724188870939368862
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: checkcast net/minecraft/class_151
      // 1a5: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a8: athrow
      // 1a9: f2d
      // 1aa: goto 1ba
      // 1ad: ldc2_w -2724188870939368862
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast net/minecraft/class_151
      // 1b6: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b9: athrow
      // 1ba: goto 1bf
      // 1bd: fneg
      // 1be: f2d
      // 1bf: ldc2_w -2723305795141179020
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c8: ldc2_w -2723975284575561776
      // 1cb: lload 2
      // 1cc: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -2723791849737147941
      // 1d4: lload 2
      // 1d5: invokedynamic Ì (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: f2d
      // 1db: dload 9
      // 1dd: aload 4
      // 1df: ifnull 20a
      // 1e2: dconst_0
      // 1e3: dcmpl
      // 1e4: fload 0
      // 1e5: swap
      // 1e6: ifle 20d
      // 1e9: goto 1f9
      // 1ec: ldc2_w -2724188870939368862
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast net/minecraft/class_151
      // 1f5: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f8: athrow
      // 1f9: f2d
      // 1fa: goto 20a
      // 1fd: ldc2_w -2724188870939368862
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_151
      // 206: invokestatic org/rusherhack/client/impl/Module_EA7FD4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 209: athrow
      // 20a: goto 20f
      // 20d: fneg
      // 20e: f2d
      // 20f: ldc2_w -2724509682858436934
      // 212: lload 2
      // 213: pop2
      // 214: pop2
      // 215: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 218: astore 0
      // 219: aload 11
      // 21b: ldc2_w -2723305795141179020
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 224: ldc2_w -2724596969339325662
      // 227: lload 2
      // 228: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: ldc2_w -2723305795141179020
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 236: ldc2_w -2723975284575561776
      // 239: lload 2
      // 23a: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: new net/minecraft/class_238
      // 242: dup
      // 243: aload 1
      // 244: aload 0
      // 245: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V
      // 248: dload 5
      // 24a: dconst_0
      // 24b: dup2_x2
      // 24c: ldc2_w -2722729929642938894
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: invokevirtual net/minecraft/class_238.method_989 (DDD)Lnet/minecraft/class_238;
      // 255: ldc2_w -2723151717346971627
      // 258: lload 2
      // 259: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_EA7FD4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w -2723604394393783715
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: putfield org/rusherhack/client/impl/Module_EA7FD4.Ӄ Z
      // 267: return
   }

   static {
      b();
      long var0 = a ^ 98131697157944L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "l9¼!Êa\u0084Ïì\u0092\u0086E5âJ\ryµ#u¥\u0095D\u009f\u0010¤ÉÙÿÄ\u0006ÖZ\u00ad1XA\u0006l\u0086\u0087\u009eM³v5Ý0\u0013Ð0R¦\u0094§\u0017y_ó,± ë-\u0010Ú*ÇZt¶ºr\u00944¡¸ëB5$ ý=}µO±,\u0084Nàå¢ÚB;¼\u009aÇ½h\u001cZ÷\u000e\u0081\u0005\u009bÅ\u0099Y\u009cÅ\u0010Î¹áHf\u001d\r~b\u000e\u009fÅ\u008c7mÛ";
      int var8 = "l9¼!Êa\u0084Ïì\u0092\u0086E5âJ\ryµ#u¥\u0095D\u009f\u0010¤ÉÙÿÄ\u0006ÖZ\u00ad1XA\u0006l\u0086\u0087\u009eM³v5Ý0\u0013Ð0R¦\u0094§\u0017y_ó,± ë-\u0010Ú*ÇZt¶ºr\u00944¡¸ëB5$ ý=}µO±,\u0084Nàå¢ÚB;¼\u009aÇ½h\u001cZ÷\u000e\u0081\u0005\u009bÅ\u0099Y\u009cÅ\u0010Î¹áHf\u001d\r~b\u000e\u009fÅ\u008c7mÛ"
         .length();
      char var5 = '@';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "Sw°è\u000bD\u0092wÎd:VÀ²+\u001cÀÁV\u0097ªZµ\u00888xD\u009d´0F« \u0094a\u0080¤)Ù\u00041Ù\u00ad\u0000z«Háïá \u001eÈ\u0083|0Ì\u0096Y\u001aßiO,c\u000e'´m \u0013\u0005vË(ÛãðSéZ";
                  var8 = "Sw°è\u000bD\u0092wÎd:VÀ²+\u001cÀÁV\u0097ªZµ\u00888xD\u009d´0F« \u0094a\u0080¤)Ù\u00041Ù\u00ad\u0000z«Háïá \u001eÈ\u0083|0Ì\u0096Y\u001aßiO,c\u000e'´m \u0013\u0005vË(ÛãðSéZ"
                     .length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27088;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_EA7FD4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_EA7FD4" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 53;
               case 1 -> 56;
               case 2 -> 0;
               case 3 -> 42;
               case 4 -> 31;
               case 5 -> 23;
               case 6 -> 37;
               case 7 -> 17;
               case 8 -> 43;
               case 9 -> 33;
               case 10 -> 21;
               case 11 -> 26;
               case 12 -> 45;
               case 13 -> 29;
               case 14 -> 62;
               case 15 -> 36;
               case 16 -> 1;
               case 17 -> 19;
               case 18 -> 9;
               case 19 -> 47;
               case 20 -> 55;
               case 21 -> 25;
               case 22 -> 50;
               case 23 -> 5;
               case 24 -> 41;
               case 25 -> 16;
               case 26 -> 12;
               case 27 -> 13;
               case 28 -> 59;
               case 29 -> 40;
               case 30 -> 38;
               case 31 -> 3;
               case 32 -> 60;
               case 33 -> 58;
               case 34 -> 6;
               case 35 -> 63;
               case 36 -> 24;
               case 37 -> 35;
               case 38 -> 30;
               case 39 -> 28;
               case 40 -> 39;
               case 41 -> 51;
               case 42 -> 20;
               case 43 -> 32;
               case 44 -> 8;
               case 45 -> 7;
               case 46 -> 18;
               case 47 -> 2;
               case 48 -> 48;
               case 49 -> 10;
               case 50 -> 4;
               case 51 -> 54;
               case 52 -> 57;
               case 53 -> 27;
               case 54 -> 22;
               case 55 -> 61;
               case 56 -> 49;
               case 57 -> 11;
               case 58 -> 34;
               case 59 -> 44;
               case 60 -> 46;
               case 61 -> 14;
               case 62 -> 15;
               default -> 52;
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
      f[0] = "el6`>8el!<27\u007f'!\"2\"xVuze";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "PD'\u0018<fPD0D0iJ\u000f0Z0|M~`\u0007a";
      f[3] = "DL\u0018m\u0015/XV\u001a1\u000f;HUQ \b(N\u0010\f&\u0013.BP\u0018m4?_J\u0016-\u0000";
      f[4] = "\"$bWO5)+s\u0018.;\" wB";
      f[5] = "\u000bp`:\u0000B\u0017jbf\u001aV\u0007i)w\u001e^\u0001ls:\u001bZ\u0014n)ĳ";
      f[6] = "\u001d\u0010IgGc\u0001\nK;]w\u0011\t\u0000*Y\u007f\u0017\fZgTf\u001bL[=\\z\u0001LA+_s\u0011\u0016]gez\u0013\u001bK;|x\u0002\u0017Zmwc\u001b\u000eJ,G";
      f[7] = "y[e8\u0016UeAgd\fAuB,u\u000bRs\u0007qs\u0010T\u007fGe8&OyEgw\nss]v\u007f\nG";
      f[8] = "2LA\u000f%79CP@I47AR\u000fe";
      f[9] = "_\u0012(N}%C\b*\u0012g1S\u000ba\u0003c9U\u000e;Nf=@\faĐ";
      f[10] = "\u0002n\u0012sDH+W\u000eiF\u00141C\u001ej\r\u00056P\u0018/P\u0003-V\u0014oDH\nG\tuJ\b>\u0019";
      f[11] = "C^A oaC^V|cnY\u0015Vbc{^d\u0004;3";
      f[12] = "=17H1H!+5\u0014+\\1(~\u0005/T7-$H\"M;m\u0017\n,_3/#";
      f[13] = "C\u0018\f6\u001a\\_\u0002\u000ej\u0000HO\u0001E{\u0004@I\u0004\u001f6\tYED\u000en\rGX\u0019E{\u0004@I\u0004\u001f6\u0001G\\\u001f\u001f6-_I\u0004\u001fQ\u0006YY\u001e?q\u000bB";
      f[14] = "\u0000NBLbi\u001cT@\u0010x}\fW\u000b\u0001|u\nRQLql\u0006\u0012C\u0007qh\u001aN@L}s\u000bII\u0007>Q\u0000XP\u000eu_\u000eH@\u0005\u007fn\u0016";
      f[15] = "\u0013a\u0014\u001eD%\u000f{\u0016B^1\u001fx]SZ9\u0019}\u0007\u001e_=\f\u007f]BS>\u0018v\u0001\u001eԗ";
      f[16] = "}\bhibjv\u0007y&\u001fre\u0000po";
      f[17] = "\u0017\u000bbO^l\u000b\u0011`\u0013Dx\u001b\u0012+\u0002@p\u001d\u0017qOMi\u0011Wc\u0004Mm\r\u000b`OAv\u001c\fi\u0004\u0002T\u0017\u001dp\rI";
      f[18] = "(\u0000b2<o\u00019~(>3\u001b-n+u\"\u001c>hn($\u00078d.<o )y42/\u0014w";
      f[19] = void.class;
      g[19] = "java/lang/Void";
      f[20] = "!6\u000f$\u0006\u0012=,\rx\u001c\u0006-/Fi\u0018\u000e+*\u001c$\u0015\u0017'j\u001dcZ\u0010'*\fe\u0003I\u0019-\u0006n\u001b\u0010\r+\u0006~\u0011\t:\f\td\u0010\u000b+6*k\u0007\u0002";
      f[21] = "_\u0010\u0005\t m_\u0010\u0012U,bE[\u0012K,wB*C\u0014u";
      f[22] = double.class;
      g[22] = "java/lang/Double";
      f[23] = "<Ry1gh H{m}|0K0|yt6Nj1Ѓ";
      f[24] = "5x\u0017\u001aw\u000f5x\u0000F{\u0000/3\u0000X{\u0015(BQ\u0000)";
      f[25] = "rUpeTPrUg9X_h\u001eg'XJoo5x\t\u0000";
      f[26] = int.class;
      g[26] = "java/lang/Integer";
      f[27] = float.class;
      g[27] = "java/lang/Float";
      f[28] = "\u001bvGi\"_\u0007lE58K\u0017o\u000e$<C\u0011jTi9G\u0004h\u000e\u008f";
      f[29] = "r*w\u0012\u001e0r*`N\u0012?ha`P\u0012*o\u00102\u000eJn";
      f[30] = "8#ZF`?$9X\u001az+4:\u0013\u000b~#2?IFs:>\u007fX\u001ew$#\"\u0013\u0018~+.4OFW<2?I%}<2";
      f[31] = "VO8o]9VO/3Q6L\u0004/-Q#Kuzr\b";
      f[32] = "ByUfl0\u0011)\u0002a\u0000\nl\u0016tCM\twHP7l/G7\u0003g;(";
      f[33] = "-:)rBq{?d+{$u70#,s+`hOKuq$((D.(";
      f[34] = "\u0018ck#mJ\u001aj*)U[O{\f11IO\u0007h*dJXn;9k\f\"";
      f[35] = "_\u0000\" \u0017xU\u0019-0'Ƥ6\u000f#<^&T\u001e.)\u001aH\\T`7I*MYus'";
      f[36] = ",C\u0012\u000b9(#\u0018Ku \"`\u001c\u0010\u0019\u0012v#BGOE.f\u0000\u0010N&5g\u000e\u0005u";
      f[37] = "S=1L8/\\fh2!%\u001fb3^\u0013r_2n\u0002D2\tr?\bu2\u0012?T";
      f[38] = "\u00021 q'U\rjy\u000f>_Nn\"c\f\u000b\r0u6[SHr\"48HI|7\u000f";
      f[39] = "<\rUFU:l\bK@2Ғ\u0000MX\rYc1MC@";
      f[40] = "\u0015aM)\u0007<Y A(b1T:\u0005\u0012\u00189Y4G#\u0018\"\u0014_A,RhL0\rm^i)";
      f[41] = "\u0004^\u0002P`$R[O\tYq\\S\u001b\u0001\u000e&\u0003\u000e@m=oL\u0004F\f+|Z_";
      f[42] = "\n5\u0014;{\u001a\u0004:N~\t\u0005\b;Kae7\\\u007f\u0010?\t\u000e\u000b#Qkf\u001f\u0002?D\u0006g\u000e\u0001=Fiv\u0007\u001d(+hg\u0004\u001f*Dyn\u0018\nGDt6]\u0017=J{l\u0018e";
      f[43] = "4K\u007fa\u001f\u0018kVa~&JnNcpOFW@c`K sCwv\u001c\u0011sX:\u001d";
      f[44] = "HTv1]x@@|&>3NTg2B$Y`k5B(ET}IU)@\u0007:$D B_\u0006%Pw[Pe3\u0007)J;";
      f[45] = "\u001a<S\u001e\u001ca\u001b9\u0001SqŒx$\u0018_\u0001o\u001b%\u001d\rL";
      f[46] = "29\u0017;\u0006:b<\t=a0\u000e<\u0001d\u000f<l}\f9\u0001Y1r\u0014n\u0004;p\u007fI`a";
      f[47] = "\u001b8ZP&\u0007\u0014c\u0003.?\rWgXB\r_\u0010>\u000f\u001fZ\u000fY8\u0002\\ \u0001VbG.";
      f[48] = "6\u0003m\u0011>3 \u00005\u0017A\u007f[\u000b:\u00078=9\u001a7\u0012|S1Py\f/1 ]lHA";
      f[49] = "3\u0004\u0006:|\t<__De\u0003\u007f[\u0004(WS=\u0001_Dz\u0004sPYuz\u001f>;";
      f[50] = "k\u001bO0\u001b%;\u001eQ6|ėW\u001c\u0016i\u0011&/\u001c\u0010t\u0000";
      f[51] = "RvQR\u000eaG`\u000f\n6zRqPTZH\u000e=\u00013Xq[w]\\IxGb0]X{E`_LQgP\r^]ReRbOTNp?`KRW'Au]\f\u000f\u001f";
      f[52] = "S\u0007\u0004xx\u0004N\u0011Kb\u0015ǆ<\fH%(\rF\u0002G\u007fm\u007fS\u0011\u0005'g\u0005]\u001e_b\u0015\u001fX\u001cXfz\u0018F\u0006H\u001at\u0014E\u001dEzp\u0013N\u0019:ug@\u0001\u0011@{h\u001aDc";
      f[53] = "f\u0013wa:x9\u000ei~\u0003>2\u0015rpD.[\u000bemhzj\u000b~ \u0003}9\ts$;\"$\u0017l\u001d";
      f[54] = "\u0007\u001aceHA\u0006\u001f1(%ɜe\u0003;p\u001fI\u0001\u00078zZ\"\u000b\u000e6oHM\u001a\u0007*z%L\u000b\u0004(xJ]\u0002\u0018=\u0015KL\u0001\u001a?zZE\u001d\u000fRoOR\u000eZcoT\u001fe";
      f[55] = "Yy>\\S*\ra\u007f[/ Pl\u001ceA!Yj#\nP(E\u007fN";
      f[56] = "HY\u0014\u0011%^\u0018\\\n\u0017BԮt^MH/]\f^KU>";
      f[57] = "\u0000i\nZ,tTqK]P~\t|*c>\u007f\u0000z\u0017\f/v\u001coz";
      f[58] = "\u001f[|*\u0016\u0003PX)\u007fsª!Vv O]LG\u007f\"\u0017a";
      f[59] = "}\u001fF.r\u0004/\u001dX|C^&a\u001bq>\u0006tZMts_";
      f[60] = "pL\u001ezC/$T_}?%yY?CQ$p_\u0003,@-lJn";
      f[61] = "RF\u000bu\u001aoDU\u001d.#k[J\u001a(OY\u0006\u000bJp#m_S@$Gi\\Y\u0005ONuWWB1[c\t\u000fz5I~]\fK5R36";
      f[62] = "g\u001a\t\u0005?\t2\u0006\u0015\u0000\u0000\u0003;\u0002+_x\u0011*~V\u00070W3\u0011\u001aF<VV";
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
               var12 = D(302633167700088L, 0L);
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
               var23 = D(302633167700088L, 0L);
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
               var23 = D(302633167700088L, 0L);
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
         if (var8 != 235 && var8 != 222 && var8 != 'N' && var8 != 194) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_EA7FD4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
