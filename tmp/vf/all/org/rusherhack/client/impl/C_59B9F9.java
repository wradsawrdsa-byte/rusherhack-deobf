package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.local.LocalAccess;

public final class C_59B9F9 extends ListHudElement$ListItem {
   private final IModule ɘ;
   private static final long b = C_D10D50.a(-3244502651777948144L, 2702478147567340112L, MethodHandles.lookup().lookupClass()).a(205403136518601L);
   private static final Object[] c = new Object[50];
   private static final String[] d = new String[50];

   @Override
   public boolean shouldRemove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_59B9F9.b J
      // 03: ldc2_w 33796289238057
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1350795602237462334
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 1346685108298620951
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/client/impl/C_59B9F9.Ϯ Lorg/rusherhack/client/impl/C_C38417;
      // 1d: swap
      // 1e: ldc2_w 1347598577197349777
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/C_59B9F9.ɘ Lorg/rusherhack/client/api/feature/module/IModule;
      // 27: ldc2_w 1350631192847448397
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast org/rusherhack/client/api/feature/module/IModule
      // 30: invokevirtual org/rusherhack/client/impl/C_C38417.æ (Lorg/rusherhack/client/api/feature/module/IModule;)Z
      // 33: iload 3
      // 34: ifeq 62
      // 37: ifne 5e
      // 3a: goto 4a
      // 3d: ldc2_w 1347539601565358064
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast java/lang/MatchException
      // 46: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 49: athrow
      // 4a: bipush 3
      // 4b: bipush 5
      // 4c: iand
      // 4d: dup
      // 4e: dup
      // 4f: pop2
      // 50: ireturn
      // 51: ldc2_w 1347539601565358064
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast java/lang/MatchException
      // 5a: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: ireturn
   }

   public C_59B9F9(C_C38417 var1, ListHudElement var2, IModule var3) {
      super(this.Ϯ = var1, var2);
      this.ɘ = var3;
   }

   private class_2561 S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_59B9F9.b J
      // 003: ldc2_w 1102540100313
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 6075150326638865664
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w 6071906146958523745
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_59B9F9.ɘ Lorg/rusherhack/client/api/feature/module/IModule;
      // 020: ldc2_w 6075344567208048124
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokeinterface org/rusherhack/client/api/feature/module/IModule.getMetadata ()Ljava/lang/String; 1
      // 02b: dup
      // 02c: astore 0
      // 02d: iload 3
      // 02e: ifne 07a
      // 031: ldc2_w 6071547394195144656
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual java/lang/String.isEmpty ()Z
      // 03a: ifne 09a
      // 03d: goto 04d
      // 040: ldc2_w 6071823839485055232
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: checkcast java/lang/MatchException
      // 049: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04c: athrow
      // 04d: aload 4
      // 04f: ldc2_w 6070990032651478759
      // 052: lload 1
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/C_59B9F9.Ϯ Lorg/rusherhack/client/impl/C_C38417;
      // 058: ldc2_w 6074359583789569281
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield org/rusherhack/client/impl/C_C38417.ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 061: ldc2_w 6074496446702837927
      // 064: lload 1
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06a: goto 07a
      // 06d: ldc2_w 6071823839485055232
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: iload 3
      // 07b: ifne 0ce
      // 07e: ldc2_w 6071924711356520337
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: getstatic org/rusherhack/client/impl/Enum_6284EF.OFF Lorg/rusherhack/client/impl/Enum_6284EF;
      // 087: if_acmpne 0b1
      // 08a: goto 09a
      // 08d: ldc2_w 6071823839485055232
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/MatchException
      // 096: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 099: athrow
      // 09a: ldc2_w 6072289387802224152
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 0a3: areturn
      // 0a4: ldc2_w 6071823839485055232
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast java/lang/MatchException
      // 0ad: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: aload 4
      // 0b3: ldc2_w 6070990032651478759
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield org/rusherhack/client/impl/C_59B9F9.Ϯ Lorg/rusherhack/client/impl/C_C38417;
      // 0bc: ldc2_w 6071758135697729739
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getfield org/rusherhack/client/impl/C_C38417.ŧ Lorg/rusherhack/core/setting/EnumSetting;
      // 0c5: ldc2_w 6074496446702837927
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ce: checkcast org/rusherhack/client/impl/Enum_061076
      // 0d1: ldc2_w 6071666169376008394
      // 0d4: lload 1
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual java/lang/Enum.ordinal ()I
      // 0da: lookupswitch 85 2 1 26 2 72
      // 0f4: aload 0
      // 0f5: goto 105
      // 0f8: ldc2_w 6071823839485055232
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast java/lang/MatchException
      // 101: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 104: athrow
      // 105: bipush 0
      // 106: ifne 105
      // 109: ldc2_w 6071116721703978354
      // 10c: lload 1
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 112: goto 130
      // 115: ldc2_w 6071823839485055232
      // 118: lload 1
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast java/lang/MatchException
      // 11e: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 121: athrow
      // 122: aload 0
      // 123: ldc2_w 6071223807207614624
      // 126: lload 1
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual java/lang/String.toUpperCase ()Ljava/lang/String;
      // 12c: goto 130
      // 12f: aload 0
      // 130: astore 0
      // 131: ldc2_w 6071575650231947389
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 13a: ldc2_w 6074804867376878674
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 143: ldc2_w 6074286382917311487
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: checkcast net/minecraft/class_124
      // 14c: invokevirtual net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 14f: astore 5
      // 151: ldc2_w 6071575650231947389
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 15a: aload 4
      // 15c: ldc2_w 6070990032651478759
      // 15f: lload 1
      // 160: pop2
      // 161: pop2
      // 162: getfield org/rusherhack/client/impl/C_59B9F9.Ϯ Lorg/rusherhack/client/impl/C_C38417;
      // 165: ldc2_w 6072331521419868042
      // 168: lload 1
      // 169: pop2
      // 16a: pop2
      // 16b: getfield org/rusherhack/client/impl/C_C38417.ƾ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 16e: ldc2_w 6075124883432395356
      // 171: lload 1
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 177: ldc2_w 6071165880676397793
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 180: astore 6
      // 182: aload 4
      // 184: ldc2_w 6070990032651478759
      // 187: lload 1
      // 188: pop2
      // 189: pop2
      // 18a: getfield org/rusherhack/client/impl/C_59B9F9.Ϯ Lorg/rusherhack/client/impl/C_C38417;
      // 18d: ldc2_w 6074359583789569281
      // 190: lload 1
      // 191: pop2
      // 192: pop2
      // 193: getfield org/rusherhack/client/impl/C_C38417.ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 196: ldc2_w 6074496446702837927
      // 199: lload 1
      // 19a: pop2
      // 19b: pop2
      // 19c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19f: checkcast org/rusherhack/client/impl/Enum_6284EF
      // 1a2: ldc2_w 6071386397388381454
      // 1a5: lload 1
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokevirtual java/lang/Enum.ordinal ()I
      // 1ab: tableswitch 25 0 2 48 229 265
      // 1c4: new java/lang/MatchException
      // 1c7: dup
      // 1c8: aconst_null
      // 1c9: dup
      // 1ca: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1cd: athrow
      // 1ce: ldc2_w 6071823839485055232
      // 1d1: lload 1
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/MatchException
      // 1d7: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1da: athrow
      // 1db: ldc "\u0015"
      // 1dd: bipush 0
      // 1de: ifne 2b1
      // 1e1: ldc2_w 6074385804956767513
      // 1e4: lload 1
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast java/lang/String
      // 1ea: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 1ed: ldc2_w 6074943074763021522
      // 1f0: lload 1
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast java/lang/String
      // 1f6: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1f9: dup
      // 1fa: astore 7
      // 1fc: ldc "x"
      // 1fe: ldc2_w 6071476106666679355
      // 201: lload 1
      // 202: pop2
      // 203: pop2
      // 204: checkcast java/lang/String
      // 207: ldc2_w 6074943074763021522
      // 20a: lload 1
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast java/lang/String
      // 210: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 213: aload 5
      // 215: ldc2_w 6075257307250616370
      // 218: lload 1
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast net/minecraft/class_2583
      // 21e: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 221: ldc2_w 6070880774497876688
      // 224: lload 1
      // 225: pop2
      // 226: pop2
      // 227: checkcast net/minecraft/class_2561
      // 22a: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 22d: aload 7
      // 22f: aload 0
      // 230: ldc2_w 6074943074763021522
      // 233: lload 1
      // 234: pop2
      // 235: pop2
      // 236: checkcast java/lang/String
      // 239: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 23c: aload 6
      // 23e: ldc2_w 6075257307250616370
      // 241: lload 1
      // 242: pop2
      // 243: pop2
      // 244: checkcast net/minecraft/class_2583
      // 247: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 24a: ldc2_w 6070880774497876688
      // 24d: lload 1
      // 24e: pop2
      // 24f: pop2
      // 250: checkcast net/minecraft/class_2561
      // 253: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 256: aload 7
      // 258: dup_x2
      // 259: ldc "h"
      // 25b: ldc2_w 6074385804956767513
      // 25e: lload 1
      // 25f: pop2
      // 260: pop2
      // 261: checkcast java/lang/String
      // 264: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 267: ldc2_w 6074943074763021522
      // 26a: lload 1
      // 26b: pop2
      // 26c: pop2
      // 26d: checkcast java/lang/String
      // 270: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 273: aload 5
      // 275: ldc2_w 6075257307250616370
      // 278: lload 1
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast net/minecraft/class_2583
      // 27e: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 281: ldc2_w 6070880774497876688
      // 284: lload 1
      // 285: pop2
      // 286: pop2
      // 287: checkcast net/minecraft/class_2561
      // 28a: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 28d: pop
      // 28e: pop2
      // 28f: areturn
      // 290: aload 0
      // 291: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " \u0001" ]
      // 296: ldc2_w 6074943074763021522
      // 299: lload 1
      // 29a: pop2
      // 29b: pop2
      // 29c: checkcast java/lang/String
      // 29f: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2a2: aload 6
      // 2a4: ldc2_w 6075257307250616370
      // 2a7: lload 1
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast net/minecraft/class_2583
      // 2ad: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 2b0: areturn
      // 2b1: goto 1dd
      // 2b4: ldc2_w 6072289387802224152
      // 2b7: lload 1
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 2bd: areturn
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_59B9F9.b J
      // 03: ldc2_w 126830767059919
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 3
      // 0a: aload 3
      // 0b: dup
      // 0c: ldc2_w -5380169730123703177
      // 0f: lload 1
      // 10: pop2
      // 11: pop2
      // 12: getfield org/rusherhack/client/impl/C_59B9F9.ɘ Lorg/rusherhack/client/api/feature/module/IModule;
      // 15: ldc2_w -5379853090062274071
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 20: astore 0
      // 21: ldc2_w -5380096082091767823
      // 24: lload 1
      // 25: pop2
      // 26: pop2
      // 27: getfield org/rusherhack/client/impl/C_59B9F9.Ϯ Lorg/rusherhack/client/impl/C_C38417;
      // 2a: ldc2_w -5380317761718580771
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: getfield org/rusherhack/client/impl/C_C38417.ŧ Lorg/rusherhack/core/setting/EnumSetting;
      // 33: ldc2_w -5378846002267848271
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3c: checkcast org/rusherhack/client/impl/Enum_061076
      // 3f: ldc2_w -5380510260337702436
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: invokevirtual java/lang/Enum.ordinal ()I
      // 48: lookupswitch 87 2 1 28 2 74
      // 64: aload 0
      // 65: goto 75
      // 68: ldc2_w -5380392229622599658
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/MatchException
      // 71: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 74: athrow
      // 75: bipush 0
      // 76: ifne 75
      // 79: ldc2_w -5379969611011038108
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 82: goto a0
      // 85: ldc2_w -5380392229622599658
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast java/lang/MatchException
      // 8e: invokestatic org/rusherhack/client/impl/C_59B9F9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 91: athrow
      // 92: aload 0
      // 93: ldc2_w -5379791954830505546
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual java/lang/String.toUpperCase ()Ljava/lang/String;
      // 9c: goto a0
      // 9f: aload 0
      // a0: astore 0
      // a1: aload 0
      // a2: ldc2_w -5379273979814216252
      // a5: lload 1
      // a6: pop2
      // a7: pop2
      // a8: checkcast java/lang/String
      // ab: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // ae: aload 3
      // af: ldc2_w -5379614942172748797
      // b2: lload 1
      // b3: pop2
      // b4: pop2
      // b5: invokevirtual org/rusherhack/client/impl/C_59B9F9.S ()Lnet/minecraft/class_2561;
      // b8: ldc2_w -5379994245759083578
      // bb: lload 1
      // bc: pop2
      // bd: pop2
      // be: checkcast net/minecraft/class_2561
      // c1: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // c4: areturn
   }

   static {
      b();
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 59;
               case 2 -> 52;
               case 3 -> 23;
               case 4 -> 45;
               case 5 -> 28;
               case 6 -> 51;
               case 7 -> 25;
               case 8 -> 60;
               case 9 -> 8;
               case 10 -> 56;
               case 11 -> 54;
               case 12 -> 35;
               case 13 -> 31;
               case 14 -> 33;
               case 15 -> 27;
               case 16 -> 24;
               case 17 -> 22;
               case 18 -> 1;
               case 19 -> 62;
               case 20 -> 63;
               case 21 -> 38;
               case 22 -> 29;
               case 23 -> 58;
               case 24 -> 7;
               case 25 -> 19;
               case 26 -> 30;
               case 27 -> 5;
               case 28 -> 61;
               case 29 -> 46;
               case 30 -> 13;
               case 31 -> 44;
               case 32 -> 53;
               case 33 -> 48;
               case 34 -> 43;
               case 35 -> 50;
               case 36 -> 47;
               case 37 -> 26;
               case 38 -> 2;
               case 39 -> 36;
               case 40 -> 16;
               case 41 -> 10;
               case 42 -> 17;
               case 43 -> 20;
               case 44 -> 34;
               case 45 -> 4;
               case 46 -> 14;
               case 47 -> 21;
               case 48 -> 3;
               case 49 -> 55;
               case 50 -> 12;
               case 51 -> 18;
               case 52 -> 6;
               case 53 -> 42;
               case 54 -> 0;
               case 55 -> 40;
               case 56 -> 15;
               case 57 -> 37;
               case 58 -> 57;
               case 59 -> 41;
               case 60 -> 32;
               case 61 -> 11;
               case 62 -> 49;
               default -> 9;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "=\u0010XGWS!\nZ\u001bMG1\t\u0011\nIO7\fKGLK\"\u000e\u0011ŧ";
      c[1] = "Sd\u0014N\u0001(O~\u0016\u0012\u001b<_}]\u0003\u001c/Y8\u0000\u0005\u0007)Ux\u0014N63I{ \u0005\u0007)Ux\u0014";
      c[2] = "\u0005\u0006u\u001c*c\u0005\u0006b@&l\u001fMb^&y\u0018<3\u0007\u007f9";
      c[3] = "\u0005rzk\u0012\\\u0005rm7\u001eS\u001f9m)\u001eF\u0018H?wK";
      c[4] = "i7\u00006c\u000eu-\u0002jy\u001ae.I{~\tck\u0014}e\u000fo+\u00006B\u001er1\u000evv";
      c[5] = "T*{\u0007l\u001f_%jH\r\u0011T.n\u0012";
      c[6] = "K(,\u0013<bW2.O&vG1e^\"~A4?\u0013'zT6eO+y@?9\u0013կ";
      c[7] = "g/U}\bfl D2u~\u007f'M{";
      c[8] = boolean.class;
      d[8] = "java/lang/Boolean";
      c[9] = "+5B\u0014w{7/@Hmo',\u000bYig!)Q\u0014d~-iV_qz-)B\u0014Fa((Wi`z0.K]";
      c[10] = int.class;
      d[10] = "java/lang/Integer";
      c[11] = "\u000b'FMbx\u0017=D\u0011xl\u0007>\u000f\u0000|d\u0001;UMq}\r{G\u0006qy\u0011'DM}b\u0000 M\u0006>D):E\u0016|h";
      c[12] = "ea9qo@ea.-cO\u007f*.3cZx[xm7\u0019";
      c[13] = "\u0017_I\"\u0001.\u0017_^~\r!\r\u0014^`\r4\ne\u000f9Zv";
      c[14] = "-\nm'k\u001d1\u0010o{q\t!\u0013$ju\u0001'\u0016~'p\u00052\u0014$Ļ";
      c[15] = "VVJ<y~JLH`cjZO\u0003qgb\\JY<bfIH\u0003Ρ";
      c[16] = "0>\u0019Z\u0002A;1\b\u0015aL.<\u0007~TN?/\u001bRCC";
      c[17] = "hy\u0010Y>:tc\u0012\u0005$.d`Y\u0014#=b%\u0019\u00188&ab\u0014\u00168&heY\u00035?b%9\u00188&ab\u0014\u00168&he";
      c[18] = "\u00169--l\u0000\n#/qv\u0014\u001a d`r\u001c\u001c%>-w\u0018\t'dǻ";
      c[19] = ":bX9\u001bB&xZe\u0001V6{\u0011t\u0006E0>Vy\u001dR'v^t\fD{Yqv\u0004R1";
      c[20] = "V+\u0019S\u00031\u0016j\u001dhГH\u001fg\u0001\n\b0\u0002p\b";
      c[21] = "/~R)q\u001c*\"\u00002\u0010B{eQ2|p/!\u0000j/',}V8rJniQ%\u0010\u001eqzM4+\u001b-(VU";
      c[22] = "DBjrlgN\u00037zQ9\u0013@Pi5+\u0013<2:;fC\u0003s8;2~";
      c[23] = "f\\ln(\u001e9[doRǌZ\u001dvho\u001d \u0010qg( g@)joZjG&-R";
      c[24] = "h@p\u000f/\\(\u0001t4Ɏ%gC!KbFe\u0018g_^";
      c[25] = "r\u001f'?\n\u0013#S;/h\u000e!R\u001c;\f\u001c!t\r\u0018h^rU.7\u0010\u0019 \u0016|R";
      c[26] = "H\u0007U2ZA\u0012_W81L\u0015F-5MJ\u0014S\u001411\u001e\u0018\u0005UeK\u0013\u001f\n\u0012X";
      c[27] = "C)Z:\u000bHH/V6e\u001d\u001e0]0\t/Is\u0003f[xJ+^+\u0004COw\f0eH\u0016+P9UC\u0010'\\W";
      c[28] = "79\\\u0014fMwxX/ù469\bE|Vla\nO\u0017\n8<J\u0013t\bcz^/";
      c[29] = "K \\y\t\u001b\t4[dk\u0018\u0010)_x<OIt\u0003\u0014Q\u0012\u0016)Yy\u0013\u0006\u00114";
      c[30] = "J\u0014g5\u0010\u0014\nUc\u000eշmE\u00176q]\u000eGLpea";
      c[31] = "dTQv}x>H\u0013i\u0019v8L\tvuDi\u000bU.!\u0013hPV,$ieWYk\u0019#0W\u0004\u007f)(6[\b\u0011";
      c[32] = "|aTcg0qf[$Z6&\\\u0013&70\nh\u00103Zw!>Vc z&1\u0011^";
      c[33] = "\u001d\u0006j\u000ffY\u0018Z8\u0014\u0007\u0007I\u001di\u0014k5\u001f_0H6b\u001b_r\u001fb\u001a\\\r1M\u0007[C\u0002u\u0012<^\u001fPns";
      c[34] = "\u0011\u001d= v5\b@5!\u0006,\u0002H0wo/x\u001bojj.\u0000\\=)8K";
      c[35] = "\rD\u0015\u0016IN\u0005\u0018P\u0016udd\u0012N@\u0012[\u000fHR\u0002\r?";
      c[36] = "Os6\"\u001b\u0001G/s\"'Ζ&%4%\u001c\u0001_eu!";
      c[37] = "W\u001a-[: \\\u001c!WTu\n\u0003*Q8G^Gz\u000bn\u0010V\u001brQ0{\f\u00070NT \u0002\u0018'Xd+\u0004\u0014+6";
      c[38] = "\u0006\u0004Q:'Y\u000b\u0003^}\u001a_\\ \txwYp\r\u0015j\u001a\u001e[[S:`\u0013\\T\u0014\u0007";
      c[39] = "\u0016/_K\u000f\u0015\u0016p_K\u007fC\u00174|\u0012\u001aAzuZDB\u0011\u0000x]K\u0005,";
      c[40] = "bt\u000f&ztj(J&Fl\u000by[-\u007fn5tLw%\u0005axUq-;lo\u000f+F";
      c[41] = "\u001d+x8\u001f\u001e]j|\u0003āgTg`a\u0014\u001fIpi";
      c[42] = "b=45\u001bB{`<4k{EJXmRP:t&t\u000fX;";
      c[43] = ";\u001e\u0007\u0012\u001d\u00063BB\u0012!ȧRI\u0005AK\u001c0\u0013]CA";
      c[44] = "$@\u000eH*\u0013)G\u0001\u000f\u0017\bbmT\rk\u0018\u0019\u001e\u000fMhUz\u001cT\u000b|i";
      c[45] = "w\t-\u0013\u0011m,\ts\u0016u{\u001c[tSHjfVs\\\u000fW!\u0006+QH-,\u0001$\u0016u";
      c[46] = "\"DxlA\u000b \u00109i}\u00104\u0010 4\u0014\u0013NC\u007f)\u0011\u00126\u0004-jCw";
      c[47] = "\\\\\u001d|l\u0002Y\u0000Og\rW\u0004V\u001alZ\u0003Y\u0000@8\r\u0000\u0002X\u0002a6\u0005^\n\u0019";
      c[48] = "\u0003]?tcgC\u001c;OƤ\u001e\fQ3\"pl]\u001d/2";
      c[49] = "\u0012\u00183\\\u000f3H\u0004qCk=N\u0000k\\\u0007\u000f\u001fG7\u0004PX\u0013\u0019lV\u0005h\u0018\u001f`Zk";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(412761782040609L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(412761782040609L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     c[var4] = var19;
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
               var23 = f(412761782040609L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 196 && var8 != 237 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_59B9F9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
