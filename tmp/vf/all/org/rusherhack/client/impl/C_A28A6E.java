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
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.local.LocalAccess;

public final class C_A28A6E extends C_CC85F7 {
   private final class_1297 Յ;
   private static final long b = C_D10D50.a(-8587264553774752294L, 3264822434448796037L, MethodHandles.lookup().lookupClass()).a(11136387743183L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] j = new Object[93];
   private static final String[] k = new String[93];

   public C_A28A6E(C_3677EA var1, class_1297 var2) {
      super(this.ʟ = var1);
      this.Յ = var2;
   }

   @Override
   public int getColor(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A28A6E.b J
      // 03: ldc2_w 79639906530124
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7447341094820016782
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull db
      // 1d: ldc2_w -7442044667483319786
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 26: ldc2_w -7441599169208739265
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast org/rusherhack/client/impl/C_3677EA
      // 2f: invokestatic org/rusherhack/client/impl/C_3677EA.Ͼ (Lorg/rusherhack/client/impl/C_3677EA;)Lorg/rusherhack/core/setting/EnumSetting;
      // 32: ldc2_w -7448453158688061132
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3b: ldc2_w -7440711047389955548
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ColorMode.DYNAMIC Lorg/rusherhack/client/api/feature/hud/ListHudElement$ColorMode;
      // 44: if_acmpne da
      // 47: goto 57
      // 4a: ldc2_w -7446802774990871110
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 1
      // 58: ldc2_w -7442044667483319786
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 61: ldc2_w -7448947074960156795
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: checkcast org/rusherhack/client/impl/C_3677EA
      // 6a: invokestatic org/rusherhack/client/impl/C_3677EA.ϑ (Lorg/rusherhack/client/impl/C_3677EA;)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 6d: ldc2_w -7441397203701269193
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 76: aload 4
      // 78: ifnonnull df
      // 7b: goto 8b
      // 7e: ldc2_w -7446802774990871110
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: ifne da
      // 8e: goto 9e
      // 91: ldc2_w -7446802774990871110
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: ldc2_w -7441470383875869133
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: invokestatic org/rusherhack/client/api/RusherHackAPI.colors ()Lorg/rusherhack/client/api/system/Colors;
      // a7: aload 1
      // a8: ldc2_w -7447487409052126348
      // ab: lload 2
      // ac: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/C_A28A6E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ldc2_w -7447813929973773935
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: getstatic org/rusherhack/client/api/system/Colors$ColorMode.STATIC Lorg/rusherhack/client/api/system/Colors$ColorMode;
      // ba: ldc2_w -7447698083372746250
      // bd: lload 2
      // be: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A28A6E.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: ldc2_w -7440392056522922313
      // c6: lload 2
      // c7: pop2
      // c8: pop2
      // c9: invokevirtual java/awt/Color.getRGB ()I
      // cc: ireturn
      // cd: ldc2_w -7446802774990871110
      // d0: lload 2
      // d1: pop2
      // d2: pop2
      // d3: checkcast net/minecraft/class_151
      // d6: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d9: athrow
      // da: aload 1
      // db: iload 0
      // dc: invokespecial org/rusherhack/client/impl/C_CC85F7.getColor (I)I
      // df: ireturn
   }

   @Override
   public boolean shouldRemove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A28A6E.b J
      // 03: ldc2_w 77544005319006
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1348744883617597280
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 1345033836888823812
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 1c: ldc2_w 1346115695459402911
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: getfield org/rusherhack/client/impl/C_3677EA.Ф Ljava/util/HashSet;
      // 25: aload 0
      // 26: ldc2_w 1348611763527121254
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 2f: ldc2_w 1345142680446380428
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 38: aload 3
      // 39: ifnonnull 67
      // 3c: ifne 63
      // 3f: goto 4f
      // 42: ldc2_w 1348171391101579176
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: bipush 4
      // 50: bipush 5
      // 51: ixor
      // 52: dup
      // 53: dup
      // 54: pop2
      // 55: ireturn
      // 56: ldc2_w 1348171391101579176
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: bipush 0
      // 64: bipush 1
      // 65: dup
      // 66: pop2
      // 67: ireturn
   }

   @Override
   public double Ԙ() {
      long var1 = b ^ 638266242020L;
      long var10000 = -2876303924478811243L;
      long var10001 = -2877208630902252595L;
      long var10002 = -2878506791556631588L;
      var10002 = -2875867258482072405L;
      return (double)Globals.mc.field_1724.method_5739(this.Յ);
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A28A6E.b J
      // 003: ldc2_w 47692523085496
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5381280705204019066
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: dup
      // 018: ldc2_w -5381424808062624128
      // 01b: lload 1
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 021: ldc2_w -5381833528489630413
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 02a: ldc2_w -5382017832638374700
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 035: ldc2_w -5382442172499475997
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast java/lang/String
      // 03e: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 041: astore 7
      // 043: ldc2_w -5382671529800482846
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 04c: ldc2_w -5383208920105131554
      // 04f: lload 1
      // 050: pop2
      // 051: pop2
      // 052: getfield org/rusherhack/client/impl/C_3677EA.Ā Lorg/rusherhack/core/setting/BooleanSetting;
      // 055: ldc2_w -5380213455956466496
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05e: checkcast java/lang/Boolean
      // 061: ldc2_w -5380767498305297119
      // 064: lload 1
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06a: ifeq 52b
      // 06d: new java/util/StringJoiner
      // 070: dup
      // 071: sipush 14540
      // 074: ldc2_w 4121687183890881163
      // 077: lload 1
      // 078: lxor
      // 079: pop2
      // 07a: pop
      // 07b: ldc "<enc:4bac54cc>"
      // 07d: ldc2_w -5381558646308229703
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: checkcast java/lang/String
      // 086: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 089: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 08c: astore 5
      // 08e: aload 4
      // 090: ldc2_w -5382671529800482846
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 099: ldc2_w -5383507058605571061
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: getfield org/rusherhack/client/impl/C_3677EA.ϵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a2: ldc2_w -5380213455956466496
      // 0a5: lload 1
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ab: checkcast java/lang/Boolean
      // 0ae: ldc2_w -5380767498305297119
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b7: aload 3
      // 0b8: ifnonnull 14c
      // 0bb: ifeq 123
      // 0be: goto 0ce
      // 0c1: ldc2_w -5380737938672482226
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: aload 4
      // 0d0: ldc2_w -5381424808062624128
      // 0d3: lload 1
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 0d9: dup
      // 0da: astore 0
      // 0db: instanceof net/minecraft/class_1542
      // 0de: aload 3
      // 0df: ifnonnull 14c
      // 0e2: ifeq 123
      // 0e5: goto 0f5
      // 0e8: ldc2_w -5380737938672482226
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: checkcast net/minecraft/class_1542
      // 0f9: astore 6
      // 0fb: aload 5
      // 0fd: aload 6
      // 0ff: ldc2_w -5382830550375427705
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual net/minecraft/class_1542.method_6983 ()Lnet/minecraft/class_1799;
      // 108: ldc2_w -5382861336692113092
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 111: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "x\u0001" ]
      // 116: ldc2_w -5383586756474642155
      // 119: lload 1
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast java/lang/CharSequence
      // 11f: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 122: pop
      // 123: aload 4
      // 125: ldc2_w -5382671529800482846
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 12e: ldc2_w -5381010446070116756
      // 131: lload 1
      // 132: pop2
      // 133: pop2
      // 134: getfield org/rusherhack/client/impl/C_3677EA.Ƙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 137: ldc2_w -5380213455956466496
      // 13a: lload 1
      // 13b: pop2
      // 13c: pop2
      // 13d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 140: checkcast java/lang/Boolean
      // 143: ldc2_w -5380767498305297119
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14c: aload 3
      // 14d: ifnonnull 209
      // 150: ifeq 1cc
      // 153: goto 163
      // 156: ldc2_w -5380737938672482226
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast net/minecraft/class_151
      // 15f: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 162: athrow
      // 163: aload 4
      // 165: ldc2_w -5381424808062624128
      // 168: lload 1
      // 169: pop2
      // 16a: pop2
      // 16b: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 16e: dup
      // 16f: astore 0
      // 170: instanceof net/minecraft/class_1309
      // 173: aload 3
      // 174: ifnonnull 209
      // 177: ifeq 1cc
      // 17a: goto 18a
      // 17d: ldc2_w -5380737938672482226
      // 180: lload 1
      // 181: pop2
      // 182: pop2
      // 183: checkcast net/minecraft/class_151
      // 186: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 189: athrow
      // 18a: aload 0
      // 18b: checkcast net/minecraft/class_1309
      // 18e: astore 6
      // 190: aload 5
      // 192: aload 6
      // 194: ldc2_w -5380311355790812828
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 19d: f2d
      // 19e: bipush 3
      // 19f: bipush 4
      // 1a0: iand
      // 1a1: bipush 1
      // 1a2: dup
      // 1a3: pop2
      // 1a4: ldc2_w -5381190516015071055
      // 1a7: lload 1
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 1ad: sipush 29259
      // 1b0: ldc2_w 7191149422504792077
      // 1b3: lload 1
      // 1b4: lxor
      // 1b5: pop2
      // 1b6: pop
      // 1b7: ldc_w "HP"
      // 1ba: invokedynamic makeConcatWithConstants (DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1bf: ldc2_w -5383586756474642155
      // 1c2: lload 1
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast java/lang/CharSequence
      // 1c8: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 1cb: pop
      // 1cc: aload 4
      // 1ce: aload 3
      // 1cf: ifnonnull 26b
      // 1d2: ldc2_w -5382671529800482846
      // 1d5: lload 1
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 1db: ldc2_w -5380880828828062626
      // 1de: lload 1
      // 1df: pop2
      // 1e0: pop2
      // 1e1: getfield org/rusherhack/client/impl/C_3677EA.R Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e4: ldc2_w -5380213455956466496
      // 1e7: lload 1
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ed: checkcast java/lang/Boolean
      // 1f0: ldc2_w -5380767498305297119
      // 1f3: lload 1
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f9: goto 209
      // 1fc: ldc2_w -5380737938672482226
      // 1ff: lload 1
      // 200: pop2
      // 201: pop2
      // 202: checkcast net/minecraft/class_151
      // 205: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 208: athrow
      // 209: ifeq 269
      // 20c: aload 5
      // 20e: aload 4
      // 210: ldc2_w -5381424808062624128
      // 213: lload 1
      // 214: pop2
      // 215: pop2
      // 216: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 219: ldc2_w -5383636479775568183
      // 21c: lload 1
      // 21d: pop2
      // 21e: pop2
      // 21f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 222: ldc2_w -5382309484684740975
      // 225: lload 1
      // 226: pop2
      // 227: pop2
      // 228: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 22b: ldc2_w -5383411191108869105
      // 22e: lload 1
      // 22f: pop2
      // 230: pop2
      // 231: checkcast net/minecraft/class_1297
      // 234: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 237: f2d
      // 238: bipush 5
      // 239: bipush 2
      // 23a: ishr
      // 23b: dup
      // 23c: dup
      // 23d: pop2
      // 23e: ldc2_w -5381190516015071055
      // 241: lload 1
      // 242: pop2
      // 243: pop2
      // 244: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 247: invokedynamic makeConcatWithConstants (D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001m" ]
      // 24c: ldc2_w -5383586756474642155
      // 24f: lload 1
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/CharSequence
      // 255: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 258: pop
      // 259: goto 269
      // 25c: ldc2_w -5380737938672482226
      // 25f: lload 1
      // 260: pop2
      // 261: pop2
      // 262: checkcast net/minecraft/class_151
      // 265: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 268: athrow
      // 269: aload 4
      // 26b: ldc2_w -5381424808062624128
      // 26e: lload 1
      // 26f: pop2
      // 270: pop2
      // 271: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 274: dup
      // 275: astore 0
      // 276: instanceof net/minecraft/class_1657
      // 279: aload 3
      // 27a: ifnonnull 40d
      // 27d: ifeq 402
      // 280: goto 290
      // 283: ldc2_w -5380737938672482226
      // 286: lload 1
      // 287: pop2
      // 288: pop2
      // 289: checkcast net/minecraft/class_151
      // 28c: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28f: athrow
      // 290: aload 0
      // 291: checkcast net/minecraft/class_1657
      // 294: astore 6
      // 296: aload 4
      // 298: ldc2_w -5382671529800482846
      // 29b: lload 1
      // 29c: pop2
      // 29d: pop2
      // 29e: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 2a1: ldc2_w -5380901787725910302
      // 2a4: lload 1
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: getfield org/rusherhack/client/impl/C_3677EA.ς Lorg/rusherhack/core/setting/BooleanSetting;
      // 2aa: ldc2_w -5380213455956466496
      // 2ad: lload 1
      // 2ae: pop2
      // 2af: pop2
      // 2b0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b3: checkcast java/lang/Boolean
      // 2b6: ldc2_w -5380767498305297119
      // 2b9: lload 1
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2bf: aload 3
      // 2c0: ifnonnull 389
      // 2c3: ifeq 360
      // 2c6: goto 2d6
      // 2c9: ldc2_w -5380737938672482226
      // 2cc: lload 1
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: checkcast net/minecraft/class_151
      // 2d2: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d5: athrow
      // 2d6: ldc2_w -5383636479775568183
      // 2d9: lload 1
      // 2da: pop2
      // 2db: pop2
      // 2dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2df: ldc2_w -5382309484684740975
      // 2e2: lload 1
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2e8: ldc2_w -5383280992805392538
      // 2eb: lload 1
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2f1: aload 4
      // 2f3: ldc2_w -5381424808062624128
      // 2f6: lload 1
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: getfield org/rusherhack/client/impl/C_A28A6E.Յ Lnet/minecraft/class_1297;
      // 2fc: ldc2_w -5382377362272110532
      // 2ff: lload 1
      // 300: pop2
      // 301: pop2
      // 302: invokevirtual net/minecraft/class_1297.method_5667 ()Ljava/util/UUID;
      // 305: ldc2_w -5383014213374253253
      // 308: lload 1
      // 309: pop2
      // 30a: pop2
      // 30b: checkcast java/util/UUID
      // 30e: invokevirtual net/minecraft/class_634.method_2871 (Ljava/util/UUID;)Lnet/minecraft/class_640;
      // 311: dup
      // 312: astore 0
      // 313: aload 3
      // 314: ifnonnull 32b
      // 317: ifnull 337
      // 31a: goto 32a
      // 31d: ldc2_w -5380737938672482226
      // 320: lload 1
      // 321: pop2
      // 322: pop2
      // 323: checkcast net/minecraft/class_151
      // 326: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 329: athrow
      // 32a: aload 0
      // 32b: ldc2_w -5381500154261144379
      // 32e: lload 1
      // 32f: pop2
      // 330: pop2
      // 331: invokevirtual net/minecraft/class_640.method_2959 ()I
      // 334: goto 33b
      // 337: bipush -1
      // 338: bipush 1
      // 339: dup
      // 33a: pop2
      // 33b: istore 8
      // 33d: aload 5
      // 33f: iload 8
      // 341: sipush 673
      // 344: ldc2_w 2350322648475967717
      // 347: lload 1
      // 348: lxor
      // 349: pop2
      // 34a: pop
      // 34b: ldc_w "ms"
      // 34e: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 353: ldc2_w -5383586756474642155
      // 356: lload 1
      // 357: pop2
      // 358: pop2
      // 359: checkcast java/lang/CharSequence
      // 35c: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 35f: pop
      // 360: aload 4
      // 362: ldc2_w -5382671529800482846
      // 365: lload 1
      // 366: pop2
      // 367: pop2
      // 368: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 36b: ldc2_w -5381165713844864102
      // 36e: lload 1
      // 36f: pop2
      // 370: pop2
      // 371: getfield org/rusherhack/client/impl/C_3677EA.õ Lorg/rusherhack/core/setting/BooleanSetting;
      // 374: ldc2_w -5380213455956466496
      // 377: lload 1
      // 378: pop2
      // 379: pop2
      // 37a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 37d: checkcast java/lang/Boolean
      // 380: ldc2_w -5380767498305297119
      // 383: lload 1
      // 384: pop2
      // 385: pop2
      // 386: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 389: aload 3
      // 38a: ifnonnull 40d
      // 38d: ifeq 402
      // 390: goto 3a0
      // 393: ldc2_w -5380737938672482226
      // 396: lload 1
      // 397: pop2
      // 398: pop2
      // 399: checkcast net/minecraft/class_151
      // 39c: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39f: athrow
      // 3a0: ldc2_w -5381068849365871421
      // 3a3: lload 1
      // 3a4: pop2
      // 3a5: pop2
      // 3a6: getstatic org/rusherhack/client/C_05A203.ճ Lorg/rusherhack/client/C_05A203;
      // 3a9: aload 6
      // 3ab: ldc2_w -5382522749119826993
      // 3ae: lload 1
      // 3af: pop2
      // 3b0: pop2
      // 3b1: checkcast net/minecraft/class_1297
      // 3b4: invokevirtual org/rusherhack/client/C_05A203.ģ (Lnet/minecraft/class_1297;)I
      // 3b7: dup
      // 3b8: istore 0
      // 3b9: aload 3
      // 3ba: ifnonnull 40d
      // 3bd: ifle 402
      // 3c0: goto 3d0
      // 3c3: ldc2_w -5380737938672482226
      // 3c6: lload 1
      // 3c7: pop2
      // 3c8: pop2
      // 3c9: checkcast net/minecraft/class_151
      // 3cc: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3cf: athrow
      // 3d0: aload 5
      // 3d2: iload 0
      // 3d3: sipush 20309
      // 3d6: ldc2_w 2399526581062692112
      // 3d9: lload 1
      // 3da: lxor
      // 3db: pop2
      // 3dc: pop
      // 3dd: ldc_w "pops"
      // 3e0: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 3e5: ldc2_w -5383586756474642155
      // 3e8: lload 1
      // 3e9: pop2
      // 3ea: pop2
      // 3eb: checkcast java/lang/CharSequence
      // 3ee: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 3f1: pop
      // 3f2: goto 402
      // 3f5: ldc2_w -5380737938672482226
      // 3f8: lload 1
      // 3f9: pop2
      // 3fa: pop2
      // 3fb: checkcast net/minecraft/class_151
      // 3fe: invokestatic org/rusherhack/client/impl/C_A28A6E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 401: athrow
      // 402: aload 5
      // 404: ldc2_w -5382985110625764955
      // 407: lload 1
      // 408: pop2
      // 409: pop2
      // 40a: invokevirtual java/util/StringJoiner.length ()I
      // 40d: ifle 52b
      // 410: ldc2_w -5381654378786966948
      // 413: lload 1
      // 414: pop2
      // 415: pop2
      // 416: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 419: ldc2_w -5380432969300194981
      // 41c: lload 1
      // 41d: pop2
      // 41e: pop2
      // 41f: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 422: ldc2_w -5381972762938586332
      // 425: lload 1
      // 426: pop2
      // 427: pop2
      // 428: checkcast net/minecraft/class_124
      // 42b: invokevirtual net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 42e: astore 6
      // 430: ldc2_w -5381654378786966948
      // 433: lload 1
      // 434: pop2
      // 435: pop2
      // 436: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 439: aload 4
      // 43b: ldc2_w -5382671529800482846
      // 43e: lload 1
      // 43f: pop2
      // 440: pop2
      // 441: getfield org/rusherhack/client/impl/C_A28A6E.ʟ Lorg/rusherhack/client/impl/C_3677EA;
      // 444: ldc2_w -5380132244040894913
      // 447: lload 1
      // 448: pop2
      // 449: pop2
      // 44a: getfield org/rusherhack/client/impl/C_3677EA.ƕ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 44d: ldc2_w -5380470132842996984
      // 450: lload 1
      // 451: pop2
      // 452: pop2
      // 453: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 456: ldc2_w -5383118753283179717
      // 459: lload 1
      // 45a: pop2
      // 45b: pop2
      // 45c: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 45f: astore 0
      // 460: ldc_w "I"
      // 463: ldc2_w -5380628448646945594
      // 466: lload 1
      // 467: pop2
      // 468: pop2
      // 469: checkcast java/lang/String
      // 46c: ldc2_w -5382442172499475997
      // 46f: lload 1
      // 470: pop2
      // 471: pop2
      // 472: checkcast java/lang/String
      // 475: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 478: dup
      // 479: astore 8
      // 47b: ldc_w "F"
      // 47e: ldc2_w -5381558646308229703
      // 481: lload 1
      // 482: pop2
      // 483: pop2
      // 484: checkcast java/lang/String
      // 487: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 48a: ldc2_w -5382442172499475997
      // 48d: lload 1
      // 48e: pop2
      // 48f: pop2
      // 490: checkcast java/lang/String
      // 493: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 496: aload 6
      // 498: ldc2_w -5382611742279478797
      // 49b: lload 1
      // 49c: pop2
      // 49d: pop2
      // 49e: checkcast net/minecraft/class_2583
      // 4a1: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 4a4: ldc2_w -5381319915931105640
      // 4a7: lload 1
      // 4a8: pop2
      // 4a9: pop2
      // 4aa: checkcast net/minecraft/class_2561
      // 4ad: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 4b0: aload 8
      // 4b2: aload 5
      // 4b4: ldc2_w -5381911327113651846
      // 4b7: lload 1
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4bd: ldc2_w -5382442172499475997
      // 4c0: lload 1
      // 4c1: pop2
      // 4c2: pop2
      // 4c3: checkcast java/lang/String
      // 4c6: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 4c9: aload 0
      // 4ca: ldc2_w -5382611742279478797
      // 4cd: lload 1
      // 4ce: pop2
      // 4cf: pop2
      // 4d0: checkcast net/minecraft/class_2583
      // 4d3: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 4d6: ldc2_w -5381319915931105640
      // 4d9: lload 1
      // 4da: pop2
      // 4db: pop2
      // 4dc: checkcast net/minecraft/class_2561
      // 4df: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 4e2: aload 8
      // 4e4: ldc_w "4"
      // 4e7: ldc2_w -5380628448646945594
      // 4ea: lload 1
      // 4eb: pop2
      // 4ec: pop2
      // 4ed: checkcast java/lang/String
      // 4f0: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4f3: ldc2_w -5382442172499475997
      // 4f6: lload 1
      // 4f7: pop2
      // 4f8: pop2
      // 4f9: checkcast java/lang/String
      // 4fc: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 4ff: aload 6
      // 501: ldc2_w -5382611742279478797
      // 504: lload 1
      // 505: pop2
      // 506: pop2
      // 507: checkcast net/minecraft/class_2583
      // 50a: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 50d: ldc2_w -5381319915931105640
      // 510: lload 1
      // 511: pop2
      // 512: pop2
      // 513: checkcast net/minecraft/class_2561
      // 516: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 519: aload 7
      // 51b: aload 8
      // 51d: ldc2_w -5381319915931105640
      // 520: lload 1
      // 521: pop2
      // 522: pop2
      // 523: checkcast net/minecraft/class_2561
      // 526: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 529: pop2
      // 52a: pop2
      // 52b: aload 7
      // 52d: areturn
   }

   static {
      b();
      long var0 = b ^ 125477737308487L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "È%\b±\u0092½úa\rù\u0011\r¿\u0089\"¥\u0010Vd\u0081Ó»\u0098¡\u001b\u0081i,4BÜ\\\u001c";
      int var8 = "È%\b±\u0092½úa\rù\u0011\r¿\u0089\"¥\u0010Vd\u0081Ó»\u0098¡\u001b\u0081i,4BÜ\\\u001c".length();
      char var5 = 16;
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
                     c = var9;
                     d = new String[4];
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

                  var6 = "ñ^gvz0}¨KZ¸\u0010ïlÍl\u0010zoÔ|\t8X\u008d±æQÉç\\è\u0084";
                  var8 = "ñ^gvz0}¨KZ¸\u0010ïlÍl\u0010zoÔ|\t8X\u008d±æQÉç\\è\u0084".length();
                  var5 = 16;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5913;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A28A6E", var10);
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
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A28A6E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 0;
               case 1 -> 29;
               case 2 -> 26;
               case 3 -> 59;
               case 4 -> 2;
               case 5 -> 57;
               case 6 -> 39;
               case 7 -> 13;
               case 8 -> 56;
               case 9 -> 42;
               case 10 -> 53;
               case 11 -> 47;
               case 12 -> 16;
               case 13 -> 24;
               case 14 -> 33;
               case 15 -> 22;
               case 16 -> 50;
               case 17 -> 58;
               case 18 -> 46;
               case 19 -> 45;
               case 20 -> 20;
               case 21 -> 55;
               case 22 -> 49;
               case 23 -> 3;
               case 24 -> 18;
               case 25 -> 14;
               case 26 -> 35;
               case 27 -> 43;
               case 28 -> 27;
               case 29 -> 9;
               case 30 -> 17;
               case 31 -> 38;
               case 32 -> 63;
               case 33 -> 8;
               case 34 -> 1;
               case 35 -> 10;
               case 36 -> 41;
               case 37 -> 21;
               case 38 -> 11;
               case 39 -> 48;
               case 40 -> 51;
               case 41 -> 44;
               case 42 -> 61;
               case 43 -> 34;
               case 44 -> 28;
               case 45 -> 32;
               case 46 -> 31;
               case 47 -> 15;
               case 48 -> 12;
               case 49 -> 60;
               case 50 -> 52;
               case 51 -> 40;
               case 52 -> 5;
               case 53 -> 7;
               case 54 -> 23;
               case 55 -> 30;
               case 56 -> 4;
               case 57 -> 36;
               case 58 -> 54;
               case 59 -> 6;
               case 60 -> 62;
               case 61 -> 25;
               case 62 -> 19;
               default -> 37;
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
      j[0] = "~Io\u0016\u0007r~IxJ\u000b}d\u0002xT\u000bhcs)\rR(";
      j[1] = "a\u0002\n\u0014V)a\u0002\u001dHZ&{I\u001dVZ3|8O\b\u000f";
      j[2] = "c\u0007\u0006Yy3h\b\u0017\u0016\u0004+{\u000f\u001e_";
      j[3] = "6\u0003$\u0015\u001bu=\f5Zz{6\u00071\u0000";
      j[4] = "z\u000bhq\u001bKz\u000b\u007f-\u0017D`@\u007f3\u0017Qg1-mO\u0015";
      j[5] = "\n!2]G?\n!%\u0001K0\u0010j%\u001fK%\u0017\u001btF\u001cg";
      j[6] = "?\u00127uj\u0010?\u0012 )f\u001f%Y 7f\n\"(rh7@";
      j[7] = float.class;
      k[7] = "java/lang/Float";
      j[8] = "Of\u0014ib3Of\u00035n<U-\u0003+n)R\\Sv?";
      j[9] = ")4D\u001c\fp)4S@\u0000\u007f3\u007fS^\u0000j4\u000e\u0007\u0006W";
      j[10] = "!\b-}6C=\u0012/!,W-\u0011d0+D+T960B'\u0014-}\u0017S:\u000e#=#";
      j[11] = "\u0006G>\u0004u\u0001\u001a]<Xo\u0015\n^wIk\u001d\f[-\u0004n\u0019\u0019YwӴ";
      j[12] = "-\u001dJ\u0017\u0006J1\u0007HK\u001c^!\u0004\u0003Z\u0018V'\u0001Y\u0017\u0015O+A^\\\u0000K+\u0001J\u00177P.\u0000_j\u0011K6\u0006C^";
      j[13] = "E\u001dc7|FY\u0007akfRI\u0004*zbZO\u0001p7oCCAqp DC\u0001`vy\u001d}\u0006j}aD|\u0006anFRD\u000bh||qK\u001ca";
      j[14] = int.class;
      k[14] = "java/lang/Integer";
      j[15] = "_\u000bu]\b{_\u000bb\u0001\u0004tE@b\u001f\u0004aB14AP\"";
      j[16] = "\n#$@Fe\u00169&\u001c\\q\u0006:m\r[b\u0000\u007f0\u000b@d\f?$@v\u007f\n=&\u000fZC\u0000%7\u0007Zw";
      j[17] = ":\u0005Ajx\b&\u001fC6b\u001c6\u001c\b'f\u00140\u0019RjȘ";
      j[18] = "e\\c6'znSryKy`Qp6g";
      j[19] = boolean.class;
      k[19] = "java/lang/Boolean";
      j[20] = "N!\u001d6dSR;\u001fj~GB8T{zOD=\u000e6\u007fKQ?Tʒ";
      j[21] = "\u0013W\u0005_\u001a\u007f\u0013W\u0012\u0003\u0016p\t\u001c\u0012\u001d\u0016e\u000em@DF";
      j[22] = "\u0004\u001eQBS4\u0018\u0004S\u001eI \b\u0007\u0018\u000fN3\u000eBC\u0018H-\u0018B{\rU)>\u0018_\u0000R";
      j[23] = double.class;
      k[23] = "java/lang/Double";
      j[24] = ")kG\u0012\t~7c]]r^\nN";
      j[25] = ",'PP>2,'G\f2=6lG\u00122(1\u001d\u0015Ijb";
      j[26] = "5mU\u007fK\u001c5mB#G\u0013/&B=G\u0006(W\u0010d\u0012G";
      j[27] = "*\u001aA\u007f _*\u001aV#,P0QV=,E7 \u0003by";
      j[28] = "o{@t2Co{W(>Lu0W6>YrA\u0002no";
      j[29] = "5i\u0017(N,+a\rg3--a\u000f.*66f\u0004;";
      j[30] = "`Vn.D:\u0015ve!Uuhnv&\\<\u0000";
      j[31] = "-@\u0012\u000e\u0013R1Z\u0010R\tF!Y[C\rN'\\\u0001\u000e\u0000W+\u001c2L\u000eE#^\u0006";
      j[32] = "J\u001b\u0010~\u00141V\u0001\u0012\"\u000e%F\u0002Y3\n-@\u0007\u0003~\u03a2";
      j[33] = "\"Lz=\u001eX)Ckrs\\)__9AA-Co9";
      j[34] = "\u0010\u0004\ttl\\\f\u001e\u000b(vH\u001c\u001d@9q[\u001aX\u001d?j]\u0016\u0018\tt[G\n\u001b=?j]\u0016\u0018\t";
      j[35] = "[2?\u0004UgF'g&\u0014j^!";
      j[36] = ",E0i;<0_25!( \\y$% &Y#i(9*\u0019\u00052:!&E\u001f&*\"\u0002g\u001e";
      j[37] = "\u0003_BSvR\u001fE@\u000flF\u000fF\u000b\u001ehN\tCQSeW\u0005\u0003V\u0004wS\t@\u000b>kK\u0003_V";
      j[38] = "F2\u0017\u000eU\nZ(\u0015RO\u001eJ+^CK\u0016L.\u0004\u000eF\u000f@n\u0016EF\u000b\\2\u0015\u000eO\nMn<IT\u000ba5\u0014eK\u001aD%\u001eT\u0003<F,\u001fRj\u0010M%";
      j[39] = "`^K:\u007fn|DIfezlG\u0002warjBX:lkf\u0002_m~ojA\u0002Wbw`^_0NtcC^Yb\u007fj";
      j[40] = "\u0012\\#H\r\u001d\fT9\u0007k\t\u000bU\u0006LW";
      j[41] = "~\n&?\u0000/ Wz|=u/\u0012y&QG|V\"{=-r\u0002`1Tr.\r{A";
      j[42] = "3y}\u0006tdn)x\u0006\u0013pa:]\u000fwbaF9\u0002n`b7m\u001d)q\f";
      j[43] = " A\u0005$7Nj\u0019\u001e/Vƭ\u0010L\u0005'=\u000e!\u0006\u0018xn";
      j[44] = "yAfA}G9\u001f\"\u001d\u0001[H\u001e#\u001dy\u000bxChGxwr\u001dy\u0006}G/V#\u0007\u0001";
      j[45] = "S?r\u0010\r\u0002\u0019gi\u001blΥc2,\u0015\n\u001d\u001dxt\u000e\u0001|Sat\u001dRM\u0019|+Nl";
      j[46] = "w\u0014\u0016sgu=\tI Y+*\u000b-q=9*-<RY-v\u001d\u001a%b' HN\u0018";
      j[47] = "\u0011(*\u001726\u0019tjl56\u000ev;;boS*W\u001ea*\u0018{6\u0016=j";
      j[48] = "sT\u000f\u000e\\M9\f\u0014\u0005=ϹC\u0003\\UOZ#S\u0014\u0011_";
      j[49] = "%b6/M\u0005o:-$,!\u00155et^\u0012ue-0N";
      j[50] = "\u001dU?` \u001aLT#i\u001e\u0016\u0011C\"kw\u001a(M\"{s|\u001a\u001a)cr\r\u000b\u0018<6\u001e";
      j[51] = "-_mV0].U,F^\f@\tl\u0005`]/\u0003x\u000ece-\u001f&\nf\n'\u000b-\t^";
      j[52] = "0\n\u0011Ta;aRZ\u000fY&9\u0011M^Y3:S\u001aU?g`\u0000N20m4\u0005\u0016\t:;aQ+]=co\u000bM\tg0;l";
      j[53] = "\u0004FcIbEN\u001exB\u0003Æ4\u00110\u0012qRTAxVa";
      j[54] = "O5aoAO_26d,Ԏ$04&^\u0018\u001e 3qU";
      j[55] = "I8;\u001a\u0019[\u0003` \u0011xƵyohA\nL\u0019? \u0005\u001a";
      j[56] = "^W>\u0000:eMQ0G\u000bgQF0\u001egU\u0006\u000bmH\u000bk\rP9D0a[\u0005my";
      j[57] = "/xX\u001a(f,r\u0019\nFԓBxOH93.&IC ";
      j[58] = "P,yn$\u0002Xj+:Z_T) 26m\u0000mph`:\u0005o*4;G_00/ZS@l{+b[\u0006>/U";
      j[59] = "&ouwq0l7n|\u0010α\u00166/+b#o \u007fn\u007fN";
      j[60] = "\u007f\u001a{b] :Y|l\"\"j\u001f]z^,{\u0012[{F*}c+q\u00122j\u000fuw\u0019+\u0007\u0019+u\u0012\"=[o!PM`\u001amfO+gZ~c\"";
      j[61] = "1\u001aF9\u0012?s^\u0012{}^\u0017hsH6\u00051\u001aF9\u0012?s^\u0012{";
      j[62] = "#6$[\u0003!&k?:\u0004>u77mPc#mc:Q:g22DTg|";
      j[63] = "\u0018a^.fxG @\"\u0004ʥ}k\u0004p|5M6O*}IGh^kxy\u001a#\u0004j\u0004";
      j[64] = "sV\u0001\u0010E\u0011)\t\u001b\u000b$\u0003\"\u00100\r^\r)\u0003kK\u001d\u000f7\u0010[\u0016VU6l";
      j[65] = "g\n\u0004F#7bW\u001f'/$ \u000f\u001cK\u001dpd^D\u0018J;f\u0012\u0000N+3:R{\u001c/6=\u0006\u0005\u0019r-\\";
      j[66] = "A\u0011\u0011D=.\u001cZKEA`\u0012L\u000fQ\u0006p{\u0012\u0016A>p\nF\t\u0006/\u001eA\u0011\u0011D=.\u001cZKEA";
      j[67] = "}gx\u0017q\u0004#as\u000e\u001c\r+v(\u000fp?{6wW\u001cT|`)\ta\u000e#z2h";
      j[68] = "q`|@o9!&9Z\r*-t'IZ}s#\u007f%3-vrr^`\" w";
      j[69] = "_e+h\u001at\u0015=0c{ϼohum\u001dk\u0011\"-v\u0016\n\t$+3FrU(4a{";
      j[70] = "P\tq]v(\u001a\u0014.\u000eHx\u001b0}W.s\u0007\u0015\u0014Zvv\u0005\u0006eKtcPj";
      j[71] = "nw\u0002i`bqt_h^rq|\u0004u%\u0019na\bq!t+\"\u000f\u007f^";
      j[72] = ",\tkxE&$O9,;{(\f2$WI\u007fOlr\u0005\u001e~\u0015-\"R`{H6CRg|K,{Z!.\u001fR";
      j[73] = "\u0012\u0011\u0001[\u001cN\u0002\u0016VPqşyDW\u0019\u000e\u0019\u0015\u001aQ\u0012\u0017t\u0010NP@LO\u001a\u0018\u0005\u0014q";
      j[74] = "\u0015As\r7DO\u001ei\u0016V\\D\u0007y\u000b:n\u0015@%Sn9\u0013Bz\u0014*\tN\t \u0015VPPB\"\u0012nX\u0016\u0010vl";
      j[75] = "4)\u001abv8j/\u0011{\u001b1b8Jzw\u00032z\u0014\"\u001b4><\u0012`{2r<\u001a\u001d";
      j[76] = "\u001ehZ~!b\u0001g^yS;\u0013qQe?\tA<\r=S7OgX?h=\u00192\f\u0002";
      j[77] = "\u001be\u000fHVq\u0014b\b\u00170*\u0017uQL\\\u0018D8\u0001\u00100/\u001fbMY\f0\u0010fJ+";
      j[78] = "a\u0017|K.d}Y\u007fXBj|\u0000=I#g`f{D?~u\u0017/[xo\u001b\n\u007fO'mj\u001b}Zr\u0001";
      j[79] = "\u000ec_`\u00079\ri\u001epiʖch\u0018a\u000f`\u001d\"@z\u0004";
      j[80] = "wht\r\u0018?=0o\u0006yŉG?'V\u000b('oo\u0012\u001b";
      j[81] = "\u001f\u0002\u0018\u0007`?\u001a_\u0003fl,X\u0007\u0000\n^z\u001a^\\W\t(\u0015\r\u000e[2\"CXZf2$[\u0006\u000e\u00187y@g";
      j[82] = "\u0016(He\u001aIEyK`sV\u0019kJ;\u001fdN'\u0015esSEo\u0012!\u0013U\to\u001a\\\u0011^\u001an\u001b;\u0002X\u0014)*";
      j[83] = "+p\u001b9\u001btvb\u0012#k(%|\u001a \u000bL!+\u001f5Vw+}Jak";
      j[84] = "gV\u0003w\"\t`\u0016\u0010rO\u0000mS$B\u0005oi\u001e\u0014drTcHA0O";
      j[85] = "P\u0005q1\u001aI\u000e\u0003z(w@\u0006\u0014!)\u001brVWz\u007fw\u001e\u0006X>#\u001b@\u0000S'NJ\u0015\u0007\u00111'\u0015I\b\nA";
      j[86] = "/P3F=z|_eC\fopTmA[: \u00055-n>s\u0000`W=op\u0005";
      j[87] = "vc\u00002KR%lV7zL%vZ>\u0016~u5\u0001hz\u0012%:E4\u0016L#1\\YG\u0019$sJ0\u0018E+h:";
      j[88] = "&R|\u0007G\u0003c[=\r#1\u000efE!b6_Y~\u0014@\u0019!\u001cwUJ";
      j[89] = "^Mv\u0012?\u001d\u0004]r\u000bN\bQ<!\u0002q\bXAqD4\u0012";
      j[90] = "`0\u000f\t_y=\"\u0006\u0013/(o6a\nM?n?\u000f\u0001U=fZ\u0002\u0006A$sb_\u0014H>\u0003";
      j[91] = "/>lB49efwIUκ\u001fi?\u0019'.\u007f9w]7";
      j[92] = "/\u0010.bCReH5i\"Ѐ\u001fW<9I@zKr:Z";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(264784768186839L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(264784768186839L, 0L);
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
               var23 = f(264784768186839L, 0L);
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
         if (var8 != 'k' && var8 != 'e' && var8 != 204 && var8 != 181) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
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
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A28A6E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
