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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class Setting_68FECE extends NullSetting implements Globals {
   public BooleanSetting ն;
   public BooleanSetting ǥ;
   public BooleanSetting Ϙ;
   public BooleanSetting Ɉ;
   public BooleanSetting Ɖ;
   public BooleanSetting ȡ;
   public boolean Ë;
   public BooleanSetting Ҁ;
   public BooleanSetting Ҥ;
   public BooleanSetting Ċ;
   public BooleanSetting ш;
   public BooleanSetting Ѩ;
   public BooleanSetting ѷ;
   public BooleanSetting Ɏ;
   public BooleanSetting ˡ;
   public BooleanSetting մ;
   public BooleanSetting Ì;
   private static int[] ʟ;
   private static final long b = C_D10D50.a(3171385665638614348L, -4499582045033627814L, MethodHandles.lookup().lookupClass()).a(46330185306968L);
   private static final String[] i;
   private static final String[] j;
   private static final Map k = new HashMap(13);
   private static final Object[] n = new Object[108];
   private static final String[] o = new String[108];

   public Setting_68FECE Ѷ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 10282332754657
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 124543601516038571
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c5
      // 1d: ldc2_w 121820724818853040
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w 124854889855019039
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 118647547234415823
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w 121820724818853040
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 123920373151684601
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w 124854889855019039
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 3
      // 6b: bipush 1
      // 6c: ishr
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 927
      // 75: ldc2_w 1207283126661488852
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc "<enc:1bf5745>"
      // 7e: ldc2_w 117502720169523503
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/String
      // 87: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 8a: iload 0
      // 8b: ldc2_w 118989655259678728
      // 8e: lload 2
      // 8f: pop2
      // 90: pop2
      // 91: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 94: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 97: ldc2_w 121820724818853040
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: putfield org/rusherhack/client/impl/Setting_68FECE.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // a0: bipush 1
      // a1: dup
      // a2: pop2
      // a3: anewarray 67
      // a6: bipush 1
      // a7: dup
      // a8: pop2
      // a9: dup
      // aa: bipush 3
      // ab: bipush 2
      // ac: ishr
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: aload 1
      // b1: ldc2_w 121820724818853040
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: getfield org/rusherhack/client/impl/Setting_68FECE.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // ba: aastore
      // bb: ldc2_w 117355159325981550
      // be: lload 2
      // bf: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: aload 1
      // c5: areturn
   }

   public Setting_68FECE Є(boolean param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 003: ldc2_w 129338286614625
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4955636048869526741
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 011: astore 5
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 1
      // 018: bipush 5
      // 019: bipush 2
      // 01a: ishr
      // 01b: dup
      // 01c: dup
      // 01d: pop2
      // 01e: iload 0
      // 01f: aload 5
      // 021: ifnonnull 052
      // 024: ifne 04e
      // 027: goto 037
      // 02a: ldc2_w -4955105110529355105
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: bipush 5
      // 038: bipush 2
      // 039: ishr
      // 03a: dup
      // 03b: dup
      // 03c: pop2
      // 03d: iload 0
      // 03e: goto 053
      // 041: ldc2_w -4955105110529355105
      // 044: lload 3
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: bipush 0
      // 04f: bipush 1
      // 050: dup
      // 051: pop2
      // 052: iload 0
      // 053: iload 0
      // 054: dup
      // 055: ldc2_w -4957983022721962875
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ό (ZZZZZ)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 05e: aload 1
      // 05f: bipush 4
      // 060: bipush 5
      // 061: ixor
      // 062: dup
      // 063: dup
      // 064: pop2
      // 065: ldc2_w -4954290629406360248
      // 068: lload 3
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual org/rusherhack/client/impl/Setting_68FECE.Ѷ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 06e: pop2
      // 06f: aload 1
      // 070: iload 0
      // 071: aload 5
      // 073: ifnonnull 0a4
      // 076: ifne 0a0
      // 079: goto 089
      // 07c: ldc2_w -4955105110529355105
      // 07f: lload 3
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: bipush 5
      // 08a: bipush 2
      // 08b: ishr
      // 08c: dup
      // 08d: dup
      // 08e: pop2
      // 08f: iload 0
      // 090: goto 0a5
      // 093: ldc2_w -4955105110529355105
      // 096: lload 3
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: bipush 0
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: iload 0
      // 0a5: ldc2_w -4957688336917207201
      // 0a8: lload 3
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokevirtual org/rusherhack/client/impl/Setting_68FECE.Ϭ (ZZ)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 0ae: pop
      // 0af: aload 1
      // 0b0: iload 0
      // 0b1: aload 5
      // 0b3: ifnonnull 0e0
      // 0b6: ifne 0df
      // 0b9: goto 0c9
      // 0bc: ldc2_w -4955105110529355105
      // 0bf: lload 3
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: bipush 3
      // 0ca: bipush 1
      // 0cb: ishr
      // 0cc: dup
      // 0cd: dup
      // 0ce: pop2
      // 0cf: goto 0e3
      // 0d2: ldc2_w -4955105110529355105
      // 0d5: lload 3
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: bipush 0
      // 0e0: bipush 1
      // 0e1: dup
      // 0e2: pop2
      // 0e3: ldc2_w -4962502467219395808
      // 0e6: lload 3
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ū (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 0ec: pop
      // 0ed: aload 1
      // 0ee: iload 0
      // 0ef: aload 5
      // 0f1: ifnonnull 11e
      // 0f4: ifne 11d
      // 0f7: goto 107
      // 0fa: ldc2_w -4955105110529355105
      // 0fd: lload 3
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: bipush 5
      // 108: bipush 2
      // 109: ishr
      // 10a: dup
      // 10b: dup
      // 10c: pop2
      // 10d: goto 121
      // 110: ldc2_w -4955105110529355105
      // 113: lload 3
      // 114: pop2
      // 115: pop2
      // 116: checkcast net/minecraft/class_151
      // 119: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11c: athrow
      // 11d: bipush 0
      // 11e: bipush 1
      // 11f: dup
      // 120: pop2
      // 121: ldc2_w -4961562277422319831
      // 124: lload 3
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual org/rusherhack/client/impl/Setting_68FECE.Ҷ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 12a: pop
      // 12b: aload 5
      // 12d: ifnonnull 1ab
      // 130: iload 0
      // 131: aload 1
      // 132: swap
      // 133: ifne 191
      // 136: goto 146
      // 139: ldc2_w -4955105110529355105
      // 13c: lload 3
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: bipush 3
      // 147: bipush 2
      // 148: ishr
      // 149: bipush 1
      // 14a: dup
      // 14b: pop2
      // 14c: ldc2_w -4961958234042406926
      // 14f: lload 3
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ӿ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 155: aload 1
      // 156: bipush 3
      // 157: bipush 1
      // 158: ishr
      // 159: dup
      // 15a: dup
      // 15b: pop2
      // 15c: ldc2_w -4954901001322519218
      // 15f: lload 3
      // 160: pop2
      // 161: pop2
      // 162: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ʵ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 165: aload 1
      // 166: bipush 5
      // 167: bipush 2
      // 168: ishr
      // 169: dup
      // 16a: dup
      // 16b: pop2
      // 16c: ldc2_w -4954128850386668252
      // 16f: lload 3
      // 170: pop2
      // 171: pop2
      // 172: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ŕ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 175: aload 1
      // 176: iload 2
      // 177: ldc2_w -4954178183141310432
      // 17a: lload 3
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual org/rusherhack/client/impl/Setting_68FECE.Ә (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 180: pop2
      // 181: pop2
      // 182: aload 1
      // 183: areturn
      // 184: ldc2_w -4955105110529355105
      // 187: lload 3
      // 188: pop2
      // 189: pop2
      // 18a: checkcast net/minecraft/class_151
      // 18d: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 190: athrow
      // 191: ldc2_w -4961545046172142961
      // 194: lload 3
      // 195: pop2
      // 196: pop2
      // 197: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ń ()Lorg/rusherhack/client/impl/Setting_68FECE;
      // 19a: aload 1
      // 19b: bipush 5
      // 19c: bipush 3
      // 19d: ishr
      // 19e: bipush 1
      // 19f: dup
      // 1a0: pop2
      // 1a1: ldc2_w -4954375847936395263
      // 1a4: lload 3
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ʑ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 1aa: pop2
      // 1ab: aload 1
      // 1ac: aload 5
      // 1ae: ifnull 1e8
      // 1b1: ldc2_w -4961652824983520036
      // 1b4: lload 3
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 1ba: ifeq 1de
      // 1bd: goto 1cd
      // 1c0: ldc2_w -4955105110529355105
      // 1c3: lload 3
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: bipush 0
      // 1ce: goto 1df
      // 1d1: ldc2_w -4955105110529355105
      // 1d4: lload 3
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: bipush 1
      // 1df: ldc2_w -4961868886071730301
      // 1e2: lload 3
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 1e8: areturn
   }

   public boolean f(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 003: ldc2_w 29321445530254
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3903103215809625660
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -3906835995512603375
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual net/minecraft/class_1297.method_5805 ()Z
      // 021: aload 4
      // 023: ifnonnull 057
      // 026: ifne 04d
      // 029: goto 039
      // 02c: ldc2_w -3903352947910270864
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 3
      // 03a: bipush 3
      // 03b: ixor
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: ireturn
      // 040: ldc2_w -3903352947910270864
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 1
      // 04e: ldc2_w -3900834456998288232
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/Setting_68FECE.Ë Z
      // 057: aload 4
      // 059: ifnonnull 0db
      // 05c: ifeq 0d7
      // 05f: goto 06f
      // 062: ldc2_w -3903352947910270864
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: aload 0
      // 070: instanceof net/minecraft/class_1309
      // 073: aload 4
      // 075: ifnonnull 0db
      // 078: goto 088
      // 07b: ldc2_w -3903352947910270864
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: ifeq 0d7
      // 08b: goto 09b
      // 08e: ldc2_w -3903352947910270864
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: checkcast net/minecraft/class_151
      // 097: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09a: athrow
      // 09b: aload 0
      // 09c: checkcast net/minecraft/class_1309
      // 09f: dup
      // 0a0: astore 5
      // 0a2: ldc2_w -3903729498211639824
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual net/minecraft/class_1309.method_29504 ()Z
      // 0ab: aload 4
      // 0ad: ifnonnull 0db
      // 0b0: ifeq 0d7
      // 0b3: goto 0c3
      // 0b6: ldc2_w -3903352947910270864
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: bipush 5
      // 0c4: bipush 3
      // 0c5: ishr
      // 0c6: bipush 1
      // 0c7: dup
      // 0c8: pop2
      // 0c9: ireturn
      // 0ca: ldc2_w -3903352947910270864
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: instanceof net/minecraft/class_746
      // 0db: aload 4
      // 0dd: ifnonnull 19e
      // 0e0: ifeq 185
      // 0e3: goto 0f3
      // 0e6: ldc2_w -3903352947910270864
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: aload 1
      // 0f4: ldc2_w -3902431254568210530
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: getfield org/rusherhack/client/impl/Setting_68FECE.ȡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0fd: aload 4
      // 0ff: ifnonnull 148
      // 102: goto 112
      // 105: ldc2_w -3903352947910270864
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: ifnull 180
      // 115: goto 125
      // 118: ldc2_w -3903352947910270864
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: aload 1
      // 126: ldc2_w -3902431254568210530
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield org/rusherhack/client/impl/Setting_68FECE.ȡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 12f: ldc2_w -3905124144021427967
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 138: goto 148
      // 13b: ldc2_w -3903352947910270864
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: checkcast java/lang/Boolean
      // 14b: ldc2_w -3905271776385682090
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 154: aload 4
      // 156: ifnonnull 184
      // 159: ifeq 180
      // 15c: goto 16c
      // 15f: ldc2_w -3903352947910270864
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: bipush 2
      // 16d: bipush 3
      // 16e: ixor
      // 16f: dup
      // 170: dup
      // 171: pop2
      // 172: ireturn
      // 173: ldc2_w -3903352947910270864
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: checkcast net/minecraft/class_151
      // 17c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17f: athrow
      // 180: bipush 0
      // 181: bipush 1
      // 182: dup
      // 183: pop2
      // 184: ireturn
      // 185: aload 0
      // 186: aload 4
      // 188: ifnonnull 1a2
      // 18b: instanceof org/rusherhack/client/C_39B1C0
      // 18e: goto 19e
      // 191: ldc2_w -3903352947910270864
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast net/minecraft/class_151
      // 19a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19d: athrow
      // 19e: ifeq 1e0
      // 1a1: aload 0
      // 1a2: checkcast org/rusherhack/client/C_39B1C0
      // 1a5: dup
      // 1a6: astore 5
      // 1a8: ldc2_w -3904889671071434040
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokevirtual org/rusherhack/client/C_39B1C0.ī ()Z
      // 1b1: aload 4
      // 1b3: ifnonnull 1df
      // 1b6: ifne 1e0
      // 1b9: goto 1c9
      // 1bc: ldc2_w -3903352947910270864
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: bipush 2
      // 1ca: bipush 5
      // 1cb: iand
      // 1cc: bipush 1
      // 1cd: dup
      // 1ce: pop2
      // 1cf: goto 1df
      // 1d2: ldc2_w -3903352947910270864
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast net/minecraft/class_151
      // 1db: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1de: athrow
      // 1df: ireturn
      // 1e0: ldc2_w -3900697400748300769
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e9: ldc2_w -3902741059901416950
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1f2: aload 4
      // 1f4: ifnonnull 235
      // 1f7: ifnull 2b1
      // 1fa: goto 20a
      // 1fd: ldc2_w -3903352947910270864
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_151
      // 206: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 209: athrow
      // 20a: ldc2_w -3900697400748300769
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 213: ldc2_w -3902741059901416950
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 21c: ldc2_w -3904701019180343659
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 225: goto 235
      // 228: ldc2_w -3903352947910270864
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_151
      // 231: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 234: athrow
      // 235: aload 4
      // 237: ifnonnull 278
      // 23a: ifnull 2b1
      // 23d: goto 24d
      // 240: ldc2_w -3903352947910270864
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: checkcast net/minecraft/class_151
      // 249: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24c: athrow
      // 24d: ldc2_w -3900697400748300769
      // 250: lload 2
      // 251: pop2
      // 252: pop2
      // 253: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 256: ldc2_w -3902741059901416950
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 25f: ldc2_w -3904701019180343659
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 268: goto 278
      // 26b: ldc2_w -3903352947910270864
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: checkcast net/minecraft/class_151
      // 274: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 277: athrow
      // 278: aload 0
      // 279: ldc2_w -3903359620438963346
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 282: aload 4
      // 284: ifnonnull 2b0
      // 287: ifeq 2b1
      // 28a: goto 29a
      // 28d: ldc2_w -3903352947910270864
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: checkcast net/minecraft/class_151
      // 296: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 299: athrow
      // 29a: bipush 3
      // 29b: bipush 2
      // 29c: ishr
      // 29d: bipush 1
      // 29e: dup
      // 29f: pop2
      // 2a0: goto 2b0
      // 2a3: ldc2_w -3903352947910270864
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: checkcast net/minecraft/class_151
      // 2ac: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2af: athrow
      // 2b0: ireturn
      // 2b1: aload 1
      // 2b2: ldc2_w -3906309348764714307
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: getfield org/rusherhack/client/impl/Setting_68FECE.Ҥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2bb: aload 4
      // 2bd: ifnonnull 2f6
      // 2c0: ifnull 38f
      // 2c3: goto 2d3
      // 2c6: ldc2_w -3903352947910270864
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: checkcast net/minecraft/class_151
      // 2cf: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d2: athrow
      // 2d3: aload 1
      // 2d4: ldc2_w -3906309348764714307
      // 2d7: lload 2
      // 2d8: pop2
      // 2d9: pop2
      // 2da: getfield org/rusherhack/client/impl/Setting_68FECE.Ҥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2dd: ldc2_w -3905124144021427967
      // 2e0: lload 2
      // 2e1: pop2
      // 2e2: pop2
      // 2e3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e6: goto 2f6
      // 2e9: ldc2_w -3903352947910270864
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: checkcast net/minecraft/class_151
      // 2f2: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f5: athrow
      // 2f6: checkcast java/lang/Boolean
      // 2f9: ldc2_w -3905271776385682090
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 302: aload 4
      // 304: ifnonnull 32e
      // 307: ifeq 38f
      // 30a: goto 31a
      // 30d: ldc2_w -3903352947910270864
      // 310: lload 2
      // 311: pop2
      // 312: pop2
      // 313: checkcast net/minecraft/class_151
      // 316: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 319: athrow
      // 31a: aload 0
      // 31b: instanceof net/minecraft/class_1657
      // 31e: goto 32e
      // 321: ldc2_w -3903352947910270864
      // 324: lload 2
      // 325: pop2
      // 326: pop2
      // 327: checkcast net/minecraft/class_151
      // 32a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32d: athrow
      // 32e: aload 4
      // 330: ifnonnull 360
      // 333: ifne 38f
      // 336: goto 346
      // 339: ldc2_w -3903352947910270864
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast net/minecraft/class_151
      // 342: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 345: athrow
      // 346: aload 0
      // 347: ldc2_w -3903941677049645674
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: invokevirtual net/minecraft/class_1297.method_16914 ()Z
      // 350: goto 360
      // 353: ldc2_w -3903352947910270864
      // 356: lload 2
      // 357: pop2
      // 358: pop2
      // 359: checkcast net/minecraft/class_151
      // 35c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35f: athrow
      // 360: aload 4
      // 362: ifnonnull 38e
      // 365: ifeq 38f
      // 368: goto 378
      // 36b: ldc2_w -3903352947910270864
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: checkcast net/minecraft/class_151
      // 374: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 377: athrow
      // 378: bipush 3
      // 379: bipush 3
      // 37a: ixor
      // 37b: bipush 1
      // 37c: dup
      // 37d: pop2
      // 37e: goto 38e
      // 381: ldc2_w -3903352947910270864
      // 384: lload 2
      // 385: pop2
      // 386: pop2
      // 387: checkcast net/minecraft/class_151
      // 38a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38d: athrow
      // 38e: ireturn
      // 38f: ldc2_w -3902877129272808168
      // 392: lload 2
      // 393: pop2
      // 394: pop2
      // 395: invokestatic org/rusherhack/client/api/RusherHackAPI.entities ()Lorg/rusherhack/client/api/system/Entities;
      // 398: astore 5
      // 39a: aload 1
      // 39b: ldc2_w -3900613906820307709
      // 39e: lload 2
      // 39f: pop2
      // 3a0: pop2
      // 3a1: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3a4: aload 4
      // 3a6: ifnonnull 722
      // 3a9: ifnull 718
      // 3ac: goto 3bc
      // 3af: ldc2_w -3903352947910270864
      // 3b2: lload 2
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: checkcast net/minecraft/class_151
      // 3b8: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3bb: athrow
      // 3bc: aload 0
      // 3bd: aload 4
      // 3bf: ifnonnull 3f9
      // 3c2: goto 3d2
      // 3c5: ldc2_w -3903352947910270864
      // 3c8: lload 2
      // 3c9: pop2
      // 3ca: pop2
      // 3cb: checkcast net/minecraft/class_151
      // 3ce: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d1: athrow
      // 3d2: instanceof net/minecraft/class_1657
      // 3d5: ifeq 718
      // 3d8: goto 3e8
      // 3db: ldc2_w -3903352947910270864
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: checkcast net/minecraft/class_151
      // 3e4: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e7: athrow
      // 3e8: aload 0
      // 3e9: goto 3f9
      // 3ec: ldc2_w -3903352947910270864
      // 3ef: lload 2
      // 3f0: pop2
      // 3f1: pop2
      // 3f2: checkcast net/minecraft/class_151
      // 3f5: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f8: athrow
      // 3f9: checkcast net/minecraft/class_1657
      // 3fc: astore 7
      // 3fe: aload 1
      // 3ff: ldc2_w -3900613906820307709
      // 402: lload 2
      // 403: pop2
      // 404: pop2
      // 405: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 408: aload 4
      // 40a: ifnonnull 453
      // 40d: ldc2_w -3905124144021427967
      // 410: lload 2
      // 411: pop2
      // 412: pop2
      // 413: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 416: checkcast java/lang/Boolean
      // 419: ldc2_w -3905271776385682090
      // 41c: lload 2
      // 41d: pop2
      // 41e: pop2
      // 41f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 422: ifne 449
      // 425: goto 435
      // 428: ldc2_w -3903352947910270864
      // 42b: lload 2
      // 42c: pop2
      // 42d: pop2
      // 42e: checkcast net/minecraft/class_151
      // 431: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 434: athrow
      // 435: bipush 5
      // 436: bipush 3
      // 437: ishr
      // 438: bipush 1
      // 439: dup
      // 43a: pop2
      // 43b: ireturn
      // 43c: ldc2_w -3903352947910270864
      // 43f: lload 2
      // 440: pop2
      // 441: pop2
      // 442: checkcast net/minecraft/class_151
      // 445: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 448: athrow
      // 449: aload 1
      // 44a: ldc2_w -3906482342356228320
      // 44d: lload 2
      // 44e: pop2
      // 44f: pop2
      // 450: getfield org/rusherhack/client/impl/Setting_68FECE.ш Lorg/rusherhack/core/setting/BooleanSetting;
      // 453: aload 4
      // 455: ifnonnull 485
      // 458: ifnull 537
      // 45b: goto 46b
      // 45e: ldc2_w -3903352947910270864
      // 461: lload 2
      // 462: pop2
      // 463: pop2
      // 464: checkcast net/minecraft/class_151
      // 467: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46a: athrow
      // 46b: aload 1
      // 46c: ldc2_w -3906482342356228320
      // 46f: lload 2
      // 470: pop2
      // 471: pop2
      // 472: getfield org/rusherhack/client/impl/Setting_68FECE.ш Lorg/rusherhack/core/setting/BooleanSetting;
      // 475: goto 485
      // 478: ldc2_w -3903352947910270864
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: checkcast net/minecraft/class_151
      // 481: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 484: athrow
      // 485: ldc2_w -3904052508491326952
      // 488: lload 2
      // 489: pop2
      // 48a: pop2
      // 48b: invokevirtual org/rusherhack/core/setting/Setting.isHidden ()Z
      // 48e: aload 4
      // 490: ifnonnull 4d5
      // 493: ifne 537
      // 496: goto 4a6
      // 499: ldc2_w -3903352947910270864
      // 49c: lload 2
      // 49d: pop2
      // 49e: pop2
      // 49f: checkcast net/minecraft/class_151
      // 4a2: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a5: athrow
      // 4a6: aload 1
      // 4a7: ldc2_w -3906482342356228320
      // 4aa: lload 2
      // 4ab: pop2
      // 4ac: pop2
      // 4ad: getfield org/rusherhack/client/impl/Setting_68FECE.ш Lorg/rusherhack/core/setting/BooleanSetting;
      // 4b0: ldc2_w -3905124144021427967
      // 4b3: lload 2
      // 4b4: pop2
      // 4b5: pop2
      // 4b6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4b9: checkcast java/lang/Boolean
      // 4bc: ldc2_w -3905271776385682090
      // 4bf: lload 2
      // 4c0: pop2
      // 4c1: pop2
      // 4c2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4c5: goto 4d5
      // 4c8: ldc2_w -3903352947910270864
      // 4cb: lload 2
      // 4cc: pop2
      // 4cd: pop2
      // 4ce: checkcast net/minecraft/class_151
      // 4d1: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d4: athrow
      // 4d5: aload 4
      // 4d7: ifnonnull 508
      // 4da: ifeq 537
      // 4dd: goto 4ed
      // 4e0: ldc2_w -3903352947910270864
      // 4e3: lload 2
      // 4e4: pop2
      // 4e5: pop2
      // 4e6: checkcast net/minecraft/class_151
      // 4e9: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4ec: athrow
      // 4ed: aload 7
      // 4ef: ldc2_w -3905906015887593011
      // 4f2: lload 2
      // 4f3: pop2
      // 4f4: pop2
      // 4f5: invokevirtual net/minecraft/class_1657.method_68878 ()Z
      // 4f8: goto 508
      // 4fb: ldc2_w -3903352947910270864
      // 4fe: lload 2
      // 4ff: pop2
      // 500: pop2
      // 501: checkcast net/minecraft/class_151
      // 504: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 507: athrow
      // 508: aload 4
      // 50a: ifnonnull 536
      // 50d: ifeq 537
      // 510: goto 520
      // 513: ldc2_w -3903352947910270864
      // 516: lload 2
      // 517: pop2
      // 518: pop2
      // 519: checkcast net/minecraft/class_151
      // 51c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51f: athrow
      // 520: bipush 3
      // 521: bipush 3
      // 522: ixor
      // 523: bipush 1
      // 524: dup
      // 525: pop2
      // 526: goto 536
      // 529: ldc2_w -3903352947910270864
      // 52c: lload 2
      // 52d: pop2
      // 52e: pop2
      // 52f: checkcast net/minecraft/class_151
      // 532: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 535: athrow
      // 536: ireturn
      // 537: ldc2_w -3900281894269238559
      // 53a: lload 2
      // 53b: pop2
      // 53c: pop2
      // 53d: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 540: astore 6
      // 542: aload 1
      // 543: aload 4
      // 545: ifnonnull 649
      // 548: ldc2_w -3905362455771749041
      // 54b: lload 2
      // 54c: pop2
      // 54d: pop2
      // 54e: getfield org/rusherhack/client/impl/Setting_68FECE.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 551: ifnull 648
      // 554: goto 564
      // 557: ldc2_w -3903352947910270864
      // 55a: lload 2
      // 55b: pop2
      // 55c: pop2
      // 55d: checkcast net/minecraft/class_151
      // 560: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 563: athrow
      // 564: aload 1
      // 565: ldc2_w -3905362455771749041
      // 568: lload 2
      // 569: pop2
      // 56a: pop2
      // 56b: getfield org/rusherhack/client/impl/Setting_68FECE.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 56e: ldc2_w -3904052508491326952
      // 571: lload 2
      // 572: pop2
      // 573: pop2
      // 574: invokevirtual org/rusherhack/core/setting/Setting.isHidden ()Z
      // 577: aload 4
      // 579: ifnonnull 652
      // 57c: goto 58c
      // 57f: ldc2_w -3903352947910270864
      // 582: lload 2
      // 583: pop2
      // 584: pop2
      // 585: checkcast net/minecraft/class_151
      // 588: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58b: athrow
      // 58c: ifne 648
      // 58f: goto 59f
      // 592: ldc2_w -3903352947910270864
      // 595: lload 2
      // 596: pop2
      // 597: pop2
      // 598: checkcast net/minecraft/class_151
      // 59b: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59e: athrow
      // 59f: aload 1
      // 5a0: ldc2_w -3905362455771749041
      // 5a3: lload 2
      // 5a4: pop2
      // 5a5: pop2
      // 5a6: getfield org/rusherhack/client/impl/Setting_68FECE.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5a9: ldc2_w -3905124144021427967
      // 5ac: lload 2
      // 5ad: pop2
      // 5ae: pop2
      // 5af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5b2: checkcast java/lang/Boolean
      // 5b5: ldc2_w -3905271776385682090
      // 5b8: lload 2
      // 5b9: pop2
      // 5ba: pop2
      // 5bb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5be: aload 4
      // 5c0: ifnonnull 652
      // 5c3: goto 5d3
      // 5c6: ldc2_w -3903352947910270864
      // 5c9: lload 2
      // 5ca: pop2
      // 5cb: pop2
      // 5cc: checkcast net/minecraft/class_151
      // 5cf: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d2: athrow
      // 5d3: ifeq 648
      // 5d6: goto 5e6
      // 5d9: ldc2_w -3903352947910270864
      // 5dc: lload 2
      // 5dd: pop2
      // 5de: pop2
      // 5df: checkcast net/minecraft/class_151
      // 5e2: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e5: athrow
      // 5e6: aload 6
      // 5e8: aload 7
      // 5ea: ldc2_w -3903822673064367286
      // 5ed: lload 2
      // 5ee: pop2
      // 5ef: pop2
      // 5f0: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 5f3: ldc2_w -3902470918228160100
      // 5f6: lload 2
      // 5f7: pop2
      // 5f8: pop2
      // 5f9: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 5fe: ldc2_w -3900898395324172853
      // 601: lload 2
      // 602: pop2
      // 603: pop2
      // 604: checkcast java/lang/String
      // 607: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 60c: aload 4
      // 60e: ifnonnull 652
      // 611: goto 621
      // 614: ldc2_w -3903352947910270864
      // 617: lload 2
      // 618: pop2
      // 619: pop2
      // 61a: checkcast net/minecraft/class_151
      // 61d: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 620: athrow
      // 621: ifeq 648
      // 624: goto 634
      // 627: ldc2_w -3903352947910270864
      // 62a: lload 2
      // 62b: pop2
      // 62c: pop2
      // 62d: checkcast net/minecraft/class_151
      // 630: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 633: athrow
      // 634: bipush 2
      // 635: bipush 5
      // 636: iand
      // 637: bipush 1
      // 638: dup
      // 639: pop2
      // 63a: ireturn
      // 63b: ldc2_w -3903352947910270864
      // 63e: lload 2
      // 63f: pop2
      // 640: pop2
      // 641: checkcast net/minecraft/class_151
      // 644: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 647: athrow
      // 648: aload 1
      // 649: ldc2_w -3906568226953440590
      // 64c: lload 2
      // 64d: pop2
      // 64e: pop2
      // 64f: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ɚ ()Z
      // 652: aload 4
      // 654: ifnonnull 717
      // 657: ifeq 713
      // 65a: goto 66a
      // 65d: ldc2_w -3903352947910270864
      // 660: lload 2
      // 661: pop2
      // 662: pop2
      // 663: checkcast net/minecraft/class_151
      // 666: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 669: athrow
      // 66a: aload 1
      // 66b: ldc2_w -3900533791408324896
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: getfield org/rusherhack/client/impl/Setting_68FECE.ˡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 674: ldc2_w -3905124144021427967
      // 677: lload 2
      // 678: pop2
      // 679: pop2
      // 67a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 67d: checkcast java/lang/Boolean
      // 680: ldc2_w -3905271776385682090
      // 683: lload 2
      // 684: pop2
      // 685: pop2
      // 686: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 689: aload 4
      // 68b: ifnonnull 717
      // 68e: goto 69e
      // 691: ldc2_w -3903352947910270864
      // 694: lload 2
      // 695: pop2
      // 696: pop2
      // 697: checkcast net/minecraft/class_151
      // 69a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69d: athrow
      // 69e: ifeq 713
      // 6a1: goto 6b1
      // 6a4: ldc2_w -3903352947910270864
      // 6a7: lload 2
      // 6a8: pop2
      // 6a9: pop2
      // 6aa: checkcast net/minecraft/class_151
      // 6ad: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b0: athrow
      // 6b1: aload 6
      // 6b3: aload 7
      // 6b5: ldc2_w -3903822673064367286
      // 6b8: lload 2
      // 6b9: pop2
      // 6ba: pop2
      // 6bb: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 6be: ldc2_w -3902470918228160100
      // 6c1: lload 2
      // 6c2: pop2
      // 6c3: pop2
      // 6c4: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 6c9: ldc2_w -3903257178883005063
      // 6cc: lload 2
      // 6cd: pop2
      // 6ce: pop2
      // 6cf: checkcast java/lang/String
      // 6d2: invokeinterface org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z 2
      // 6d7: aload 4
      // 6d9: ifnonnull 717
      // 6dc: goto 6ec
      // 6df: ldc2_w -3903352947910270864
      // 6e2: lload 2
      // 6e3: pop2
      // 6e4: pop2
      // 6e5: checkcast net/minecraft/class_151
      // 6e8: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6eb: athrow
      // 6ec: ifne 713
      // 6ef: goto 6ff
      // 6f2: ldc2_w -3903352947910270864
      // 6f5: lload 2
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: checkcast net/minecraft/class_151
      // 6fb: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6fe: athrow
      // 6ff: bipush 3
      // 700: bipush 2
      // 701: ishr
      // 702: bipush 1
      // 703: dup
      // 704: pop2
      // 705: ireturn
      // 706: ldc2_w -3903352947910270864
      // 709: lload 2
      // 70a: pop2
      // 70b: pop2
      // 70c: checkcast net/minecraft/class_151
      // 70f: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 712: athrow
      // 713: bipush 1
      // 714: dup
      // 715: dup
      // 716: pop2
      // 717: ireturn
      // 718: aload 1
      // 719: ldc2_w -3900160445456485153
      // 71c: lload 2
      // 71d: pop2
      // 71e: pop2
      // 71f: getfield org/rusherhack/client/impl/Setting_68FECE.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 722: aload 4
      // 724: ifnonnull 7ad
      // 727: ifnull 7a3
      // 72a: goto 73a
      // 72d: ldc2_w -3903352947910270864
      // 730: lload 2
      // 731: pop2
      // 732: pop2
      // 733: checkcast net/minecraft/class_151
      // 736: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 739: athrow
      // 73a: aload 5
      // 73c: aload 0
      // 73d: ldc2_w -3903022822810247341
      // 740: lload 2
      // 741: pop2
      // 742: pop2
      // 743: checkcast net/minecraft/class_1297
      // 746: invokeinterface org/rusherhack/client/api/system/Entities.isHostileMob (Lnet/minecraft/class_1297;)Z 2
      // 74b: aload 4
      // 74d: ifnonnull 7a2
      // 750: goto 760
      // 753: ldc2_w -3903352947910270864
      // 756: lload 2
      // 757: pop2
      // 758: pop2
      // 759: checkcast net/minecraft/class_151
      // 75c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75f: athrow
      // 760: ifeq 7a3
      // 763: goto 773
      // 766: ldc2_w -3903352947910270864
      // 769: lload 2
      // 76a: pop2
      // 76b: pop2
      // 76c: checkcast net/minecraft/class_151
      // 76f: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 772: athrow
      // 773: aload 1
      // 774: ldc2_w -3900160445456485153
      // 777: lload 2
      // 778: pop2
      // 779: pop2
      // 77a: getfield org/rusherhack/client/impl/Setting_68FECE.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 77d: ldc2_w -3905124144021427967
      // 780: lload 2
      // 781: pop2
      // 782: pop2
      // 783: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 786: checkcast java/lang/Boolean
      // 789: ldc2_w -3905271776385682090
      // 78c: lload 2
      // 78d: pop2
      // 78e: pop2
      // 78f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 792: goto 7a2
      // 795: ldc2_w -3903352947910270864
      // 798: lload 2
      // 799: pop2
      // 79a: pop2
      // 79b: checkcast net/minecraft/class_151
      // 79e: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a1: athrow
      // 7a2: ireturn
      // 7a3: aload 1
      // 7a4: ldc2_w -3905982765045987774
      // 7a7: lload 2
      // 7a8: pop2
      // 7a9: pop2
      // 7aa: getfield org/rusherhack/client/impl/Setting_68FECE.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7ad: aload 4
      // 7af: ifnonnull 838
      // 7b2: ifnull 82e
      // 7b5: goto 7c5
      // 7b8: ldc2_w -3903352947910270864
      // 7bb: lload 2
      // 7bc: pop2
      // 7bd: pop2
      // 7be: checkcast net/minecraft/class_151
      // 7c1: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c4: athrow
      // 7c5: aload 5
      // 7c7: aload 0
      // 7c8: ldc2_w -3905237599639634870
      // 7cb: lload 2
      // 7cc: pop2
      // 7cd: pop2
      // 7ce: checkcast net/minecraft/class_1297
      // 7d1: invokeinterface org/rusherhack/client/api/system/Entities.isNeutralMob (Lnet/minecraft/class_1297;)Z 2
      // 7d6: aload 4
      // 7d8: ifnonnull 82d
      // 7db: goto 7eb
      // 7de: ldc2_w -3903352947910270864
      // 7e1: lload 2
      // 7e2: pop2
      // 7e3: pop2
      // 7e4: checkcast net/minecraft/class_151
      // 7e7: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7ea: athrow
      // 7eb: ifeq 82e
      // 7ee: goto 7fe
      // 7f1: ldc2_w -3903352947910270864
      // 7f4: lload 2
      // 7f5: pop2
      // 7f6: pop2
      // 7f7: checkcast net/minecraft/class_151
      // 7fa: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7fd: athrow
      // 7fe: aload 1
      // 7ff: ldc2_w -3905982765045987774
      // 802: lload 2
      // 803: pop2
      // 804: pop2
      // 805: getfield org/rusherhack/client/impl/Setting_68FECE.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 808: ldc2_w -3905124144021427967
      // 80b: lload 2
      // 80c: pop2
      // 80d: pop2
      // 80e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 811: checkcast java/lang/Boolean
      // 814: ldc2_w -3905271776385682090
      // 817: lload 2
      // 818: pop2
      // 819: pop2
      // 81a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 81d: goto 82d
      // 820: ldc2_w -3903352947910270864
      // 823: lload 2
      // 824: pop2
      // 825: pop2
      // 826: checkcast net/minecraft/class_151
      // 829: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82c: athrow
      // 82d: ireturn
      // 82e: aload 1
      // 82f: ldc2_w -3902606671496773279
      // 832: lload 2
      // 833: pop2
      // 834: pop2
      // 835: getfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 838: aload 4
      // 83a: ifnonnull a31
      // 83d: ifnull a27
      // 840: goto 850
      // 843: ldc2_w -3903352947910270864
      // 846: lload 2
      // 847: pop2
      // 848: pop2
      // 849: checkcast net/minecraft/class_151
      // 84c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84f: athrow
      // 850: aload 5
      // 852: aload 0
      // 853: ldc2_w -3903640097104224773
      // 856: lload 2
      // 857: pop2
      // 858: pop2
      // 859: checkcast net/minecraft/class_1297
      // 85c: invokeinterface org/rusherhack/client/api/system/Entities.isPassiveMob (Lnet/minecraft/class_1297;)Z 2
      // 861: ifeq a27
      // 864: goto 874
      // 867: ldc2_w -3903352947910270864
      // 86a: lload 2
      // 86b: pop2
      // 86c: pop2
      // 86d: checkcast net/minecraft/class_151
      // 870: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 873: athrow
      // 874: aload 1
      // 875: ldc2_w -3906630920394571301
      // 878: lload 2
      // 879: pop2
      // 87a: pop2
      // 87b: getfield org/rusherhack/client/impl/Setting_68FECE.ǥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 87e: aload 4
      // 880: ifnonnull a1a
      // 883: goto 893
      // 886: ldc2_w -3903352947910270864
      // 889: lload 2
      // 88a: pop2
      // 88b: pop2
      // 88c: checkcast net/minecraft/class_151
      // 88f: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 892: athrow
      // 893: ifnull a07
      // 896: goto 8a6
      // 899: ldc2_w -3903352947910270864
      // 89c: lload 2
      // 89d: pop2
      // 89e: pop2
      // 89f: checkcast net/minecraft/class_151
      // 8a2: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a5: athrow
      // 8a6: aload 1
      // 8a7: ldc2_w -3906630920394571301
      // 8aa: lload 2
      // 8ab: pop2
      // 8ac: pop2
      // 8ad: getfield org/rusherhack/client/impl/Setting_68FECE.ǥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 8b0: ldc2_w -3905124144021427967
      // 8b3: lload 2
      // 8b4: pop2
      // 8b5: pop2
      // 8b6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8b9: checkcast java/lang/Boolean
      // 8bc: ldc2_w -3905271776385682090
      // 8bf: lload 2
      // 8c0: pop2
      // 8c1: pop2
      // 8c2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 8c5: aload 4
      // 8c7: ifnonnull a26
      // 8ca: goto 8da
      // 8cd: ldc2_w -3903352947910270864
      // 8d0: lload 2
      // 8d1: pop2
      // 8d2: pop2
      // 8d3: checkcast net/minecraft/class_151
      // 8d6: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8d9: athrow
      // 8da: ifeq a07
      // 8dd: goto 8ed
      // 8e0: ldc2_w -3903352947910270864
      // 8e3: lload 2
      // 8e4: pop2
      // 8e5: pop2
      // 8e6: checkcast net/minecraft/class_151
      // 8e9: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8ec: athrow
      // 8ed: aload 0
      // 8ee: instanceof net/minecraft/class_1321
      // 8f1: aload 4
      // 8f3: ifnonnull 959
      // 8f6: goto 906
      // 8f9: ldc2_w -3903352947910270864
      // 8fc: lload 2
      // 8fd: pop2
      // 8fe: pop2
      // 8ff: checkcast net/minecraft/class_151
      // 902: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 905: athrow
      // 906: ifeq 955
      // 909: goto 919
      // 90c: ldc2_w -3903352947910270864
      // 90f: lload 2
      // 910: pop2
      // 911: pop2
      // 912: checkcast net/minecraft/class_151
      // 915: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 918: athrow
      // 919: aload 0
      // 91a: checkcast net/minecraft/class_1321
      // 91d: dup
      // 91e: astore 6
      // 920: ldc2_w -3905730376056841549
      // 923: lload 2
      // 924: pop2
      // 925: pop2
      // 926: invokevirtual net/minecraft/class_1321.method_6181 ()Z
      // 929: aload 4
      // 92b: ifnonnull 959
      // 92e: ifeq 955
      // 931: goto 941
      // 934: ldc2_w -3903352947910270864
      // 937: lload 2
      // 938: pop2
      // 939: pop2
      // 93a: checkcast net/minecraft/class_151
      // 93d: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 940: athrow
      // 941: bipush 3
      // 942: bipush 2
      // 943: ishr
      // 944: bipush 1
      // 945: dup
      // 946: pop2
      // 947: ireturn
      // 948: ldc2_w -3903352947910270864
      // 94b: lload 2
      // 94c: pop2
      // 94d: pop2
      // 94e: checkcast net/minecraft/class_151
      // 951: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 954: athrow
      // 955: aload 0
      // 956: instanceof net/minecraft/class_1496
      // 959: aload 4
      // 95b: ifnonnull 9b1
      // 95e: ifeq 9ad
      // 961: goto 971
      // 964: ldc2_w -3903352947910270864
      // 967: lload 2
      // 968: pop2
      // 969: pop2
      // 96a: checkcast net/minecraft/class_151
      // 96d: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 970: athrow
      // 971: aload 0
      // 972: checkcast net/minecraft/class_1496
      // 975: dup
      // 976: astore 6
      // 978: ldc2_w -3900199101785646499
      // 97b: lload 2
      // 97c: pop2
      // 97d: pop2
      // 97e: invokevirtual net/minecraft/class_1496.method_6727 ()Z
      // 981: aload 4
      // 983: ifnonnull 9b1
      // 986: ifeq 9ad
      // 989: goto 999
      // 98c: ldc2_w -3903352947910270864
      // 98f: lload 2
      // 990: pop2
      // 991: pop2
      // 992: checkcast net/minecraft/class_151
      // 995: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 998: athrow
      // 999: bipush 3
      // 99a: bipush 2
      // 99b: ishr
      // 99c: bipush 1
      // 99d: dup
      // 99e: pop2
      // 99f: ireturn
      // 9a0: ldc2_w -3903352947910270864
      // 9a3: lload 2
      // 9a4: pop2
      // 9a5: pop2
      // 9a6: checkcast net/minecraft/class_151
      // 9a9: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9ac: athrow
      // 9ad: aload 0
      // 9ae: instanceof net/minecraft/class_6025
      // 9b1: aload 4
      // 9b3: ifnonnull a26
      // 9b6: ifeq a07
      // 9b9: goto 9c9
      // 9bc: ldc2_w -3903352947910270864
      // 9bf: lload 2
      // 9c0: pop2
      // 9c1: pop2
      // 9c2: checkcast net/minecraft/class_151
      // 9c5: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c8: athrow
      // 9c9: aload 0
      // 9ca: checkcast net/minecraft/class_6025
      // 9cd: dup
      // 9ce: astore 6
      // 9d0: ldc2_w -3906082864164590104
      // 9d3: lload 2
      // 9d4: pop2
      // 9d5: pop2
      // 9d6: invokeinterface net/minecraft/class_6025.method_66287 ()Lnet/minecraft/class_10583; 1
      // 9db: aload 4
      // 9dd: ifnonnull a1a
      // 9e0: ifnull a07
      // 9e3: goto 9f3
      // 9e6: ldc2_w -3903352947910270864
      // 9e9: lload 2
      // 9ea: pop2
      // 9eb: pop2
      // 9ec: checkcast net/minecraft/class_151
      // 9ef: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f2: athrow
      // 9f3: bipush 3
      // 9f4: bipush 3
      // 9f5: ixor
      // 9f6: bipush 1
      // 9f7: dup
      // 9f8: pop2
      // 9f9: ireturn
      // 9fa: ldc2_w -3903352947910270864
      // 9fd: lload 2
      // 9fe: pop2
      // 9ff: pop2
      // a00: checkcast net/minecraft/class_151
      // a03: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a06: athrow
      // a07: aload 1
      // a08: ldc2_w -3902606671496773279
      // a0b: lload 2
      // a0c: pop2
      // a0d: pop2
      // a0e: getfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // a11: ldc2_w -3905124144021427967
      // a14: lload 2
      // a15: pop2
      // a16: pop2
      // a17: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a1a: checkcast java/lang/Boolean
      // a1d: ldc2_w -3905271776385682090
      // a20: lload 2
      // a21: pop2
      // a22: pop2
      // a23: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a26: ireturn
      // a27: aload 1
      // a28: ldc2_w -3904440889586484848
      // a2b: lload 2
      // a2c: pop2
      // a2d: pop2
      // a2e: getfield org/rusherhack/client/impl/Setting_68FECE.Ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // a31: aload 4
      // a33: ifnonnull abc
      // a36: ifnull ab2
      // a39: goto a49
      // a3c: ldc2_w -3903352947910270864
      // a3f: lload 2
      // a40: pop2
      // a41: pop2
      // a42: checkcast net/minecraft/class_151
      // a45: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a48: athrow
      // a49: aload 5
      // a4b: aload 0
      // a4c: ldc2_w -3900583288046040789
      // a4f: lload 2
      // a50: pop2
      // a51: pop2
      // a52: checkcast net/minecraft/class_1297
      // a55: invokeinterface org/rusherhack/client/api/system/Entities.isVehicleEntity (Lnet/minecraft/class_1297;)Z 2
      // a5a: aload 4
      // a5c: ifnonnull ab1
      // a5f: goto a6f
      // a62: ldc2_w -3903352947910270864
      // a65: lload 2
      // a66: pop2
      // a67: pop2
      // a68: checkcast net/minecraft/class_151
      // a6b: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6e: athrow
      // a6f: ifeq ab2
      // a72: goto a82
      // a75: ldc2_w -3903352947910270864
      // a78: lload 2
      // a79: pop2
      // a7a: pop2
      // a7b: checkcast net/minecraft/class_151
      // a7e: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a81: athrow
      // a82: aload 1
      // a83: ldc2_w -3904440889586484848
      // a86: lload 2
      // a87: pop2
      // a88: pop2
      // a89: getfield org/rusherhack/client/impl/Setting_68FECE.Ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // a8c: ldc2_w -3905124144021427967
      // a8f: lload 2
      // a90: pop2
      // a91: pop2
      // a92: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a95: checkcast java/lang/Boolean
      // a98: ldc2_w -3905271776385682090
      // a9b: lload 2
      // a9c: pop2
      // a9d: pop2
      // a9e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // aa1: goto ab1
      // aa4: ldc2_w -3903352947910270864
      // aa7: lload 2
      // aa8: pop2
      // aa9: pop2
      // aaa: checkcast net/minecraft/class_151
      // aad: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ab0: athrow
      // ab1: ireturn
      // ab2: aload 1
      // ab3: ldc2_w -3900362235378774650
      // ab6: lload 2
      // ab7: pop2
      // ab8: pop2
      // ab9: getfield org/rusherhack/client/impl/Setting_68FECE.Ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // abc: aload 4
      // abe: ifnonnull b3a
      // ac1: ifnull b30
      // ac4: goto ad4
      // ac7: ldc2_w -3903352947910270864
      // aca: lload 2
      // acb: pop2
      // acc: pop2
      // acd: checkcast net/minecraft/class_151
      // ad0: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ad3: athrow
      // ad4: aload 0
      // ad5: instanceof net/minecraft/class_1511
      // ad8: aload 4
      // ada: ifnonnull b2f
      // add: goto aed
      // ae0: ldc2_w -3903352947910270864
      // ae3: lload 2
      // ae4: pop2
      // ae5: pop2
      // ae6: checkcast net/minecraft/class_151
      // ae9: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aec: athrow
      // aed: ifeq b30
      // af0: goto b00
      // af3: ldc2_w -3903352947910270864
      // af6: lload 2
      // af7: pop2
      // af8: pop2
      // af9: checkcast net/minecraft/class_151
      // afc: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aff: athrow
      // b00: aload 1
      // b01: ldc2_w -3900362235378774650
      // b04: lload 2
      // b05: pop2
      // b06: pop2
      // b07: getfield org/rusherhack/client/impl/Setting_68FECE.Ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // b0a: ldc2_w -3905124144021427967
      // b0d: lload 2
      // b0e: pop2
      // b0f: pop2
      // b10: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b13: checkcast java/lang/Boolean
      // b16: ldc2_w -3905271776385682090
      // b19: lload 2
      // b1a: pop2
      // b1b: pop2
      // b1c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // b1f: goto b2f
      // b22: ldc2_w -3903352947910270864
      // b25: lload 2
      // b26: pop2
      // b27: pop2
      // b28: checkcast net/minecraft/class_151
      // b2b: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b2e: athrow
      // b2f: ireturn
      // b30: aload 1
      // b31: ldc2_w -3904199008470305028
      // b34: lload 2
      // b35: pop2
      // b36: pop2
      // b37: getfield org/rusherhack/client/impl/Setting_68FECE.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // b3a: aload 4
      // b3c: ifnonnull bb8
      // b3f: ifnull bae
      // b42: goto b52
      // b45: ldc2_w -3903352947910270864
      // b48: lload 2
      // b49: pop2
      // b4a: pop2
      // b4b: checkcast net/minecraft/class_151
      // b4e: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b51: athrow
      // b52: aload 0
      // b53: instanceof net/minecraft/class_1542
      // b56: aload 4
      // b58: ifnonnull bad
      // b5b: goto b6b
      // b5e: ldc2_w -3903352947910270864
      // b61: lload 2
      // b62: pop2
      // b63: pop2
      // b64: checkcast net/minecraft/class_151
      // b67: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b6a: athrow
      // b6b: ifeq bae
      // b6e: goto b7e
      // b71: ldc2_w -3903352947910270864
      // b74: lload 2
      // b75: pop2
      // b76: pop2
      // b77: checkcast net/minecraft/class_151
      // b7a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7d: athrow
      // b7e: aload 1
      // b7f: ldc2_w -3904199008470305028
      // b82: lload 2
      // b83: pop2
      // b84: pop2
      // b85: getfield org/rusherhack/client/impl/Setting_68FECE.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // b88: ldc2_w -3905124144021427967
      // b8b: lload 2
      // b8c: pop2
      // b8d: pop2
      // b8e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b91: checkcast java/lang/Boolean
      // b94: ldc2_w -3905271776385682090
      // b97: lload 2
      // b98: pop2
      // b99: pop2
      // b9a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // b9d: goto bad
      // ba0: ldc2_w -3903352947910270864
      // ba3: lload 2
      // ba4: pop2
      // ba5: pop2
      // ba6: checkcast net/minecraft/class_151
      // ba9: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bac: athrow
      // bad: ireturn
      // bae: aload 1
      // baf: ldc2_w -3903570958786847450
      // bb2: lload 2
      // bb3: pop2
      // bb4: pop2
      // bb5: getfield org/rusherhack/client/impl/Setting_68FECE.ն Lorg/rusherhack/core/setting/BooleanSetting;
      // bb8: aload 4
      // bba: ifnonnull c43
      // bbd: ifnull c39
      // bc0: goto bd0
      // bc3: ldc2_w -3903352947910270864
      // bc6: lload 2
      // bc7: pop2
      // bc8: pop2
      // bc9: checkcast net/minecraft/class_151
      // bcc: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bcf: athrow
      // bd0: aload 5
      // bd2: aload 0
      // bd3: ldc2_w -3902974434642579506
      // bd6: lload 2
      // bd7: pop2
      // bd8: pop2
      // bd9: checkcast net/minecraft/class_1297
      // bdc: invokeinterface org/rusherhack/client/api/system/Entities.isProjectileEntity (Lnet/minecraft/class_1297;)Z 2
      // be1: aload 4
      // be3: ifnonnull c38
      // be6: goto bf6
      // be9: ldc2_w -3903352947910270864
      // bec: lload 2
      // bed: pop2
      // bee: pop2
      // bef: checkcast net/minecraft/class_151
      // bf2: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bf5: athrow
      // bf6: ifeq c39
      // bf9: goto c09
      // bfc: ldc2_w -3903352947910270864
      // bff: lload 2
      // c00: pop2
      // c01: pop2
      // c02: checkcast net/minecraft/class_151
      // c05: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c08: athrow
      // c09: aload 1
      // c0a: ldc2_w -3903570958786847450
      // c0d: lload 2
      // c0e: pop2
      // c0f: pop2
      // c10: getfield org/rusherhack/client/impl/Setting_68FECE.ն Lorg/rusherhack/core/setting/BooleanSetting;
      // c13: ldc2_w -3905124144021427967
      // c16: lload 2
      // c17: pop2
      // c18: pop2
      // c19: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // c1c: checkcast java/lang/Boolean
      // c1f: ldc2_w -3905271776385682090
      // c22: lload 2
      // c23: pop2
      // c24: pop2
      // c25: invokevirtual java/lang/Boolean.booleanValue ()Z
      // c28: goto c38
      // c2b: ldc2_w -3903352947910270864
      // c2e: lload 2
      // c2f: pop2
      // c30: pop2
      // c31: checkcast net/minecraft/class_151
      // c34: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c37: athrow
      // c38: ireturn
      // c39: aload 1
      // c3a: ldc2_w -3905420012679524976
      // c3d: lload 2
      // c3e: pop2
      // c3f: pop2
      // c40: getfield org/rusherhack/client/impl/Setting_68FECE.Ì Lorg/rusherhack/core/setting/BooleanSetting;
      // c43: aload 4
      // c45: ifnonnull c7e
      // c48: ifnull cb6
      // c4b: goto c5b
      // c4e: ldc2_w -3903352947910270864
      // c51: lload 2
      // c52: pop2
      // c53: pop2
      // c54: checkcast net/minecraft/class_151
      // c57: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c5a: athrow
      // c5b: aload 1
      // c5c: ldc2_w -3905420012679524976
      // c5f: lload 2
      // c60: pop2
      // c61: pop2
      // c62: getfield org/rusherhack/client/impl/Setting_68FECE.Ì Lorg/rusherhack/core/setting/BooleanSetting;
      // c65: ldc2_w -3905124144021427967
      // c68: lload 2
      // c69: pop2
      // c6a: pop2
      // c6b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // c6e: goto c7e
      // c71: ldc2_w -3903352947910270864
      // c74: lload 2
      // c75: pop2
      // c76: pop2
      // c77: checkcast net/minecraft/class_151
      // c7a: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c7d: athrow
      // c7e: checkcast java/lang/Boolean
      // c81: ldc2_w -3905271776385682090
      // c84: lload 2
      // c85: pop2
      // c86: pop2
      // c87: invokevirtual java/lang/Boolean.booleanValue ()Z
      // c8a: aload 4
      // c8c: ifnonnull cba
      // c8f: ifeq cb6
      // c92: goto ca2
      // c95: ldc2_w -3903352947910270864
      // c98: lload 2
      // c99: pop2
      // c9a: pop2
      // c9b: checkcast net/minecraft/class_151
      // c9e: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca1: athrow
      // ca2: bipush 5
      // ca3: bipush 2
      // ca4: ishr
      // ca5: dup
      // ca6: dup
      // ca7: pop2
      // ca8: ireturn
      // ca9: ldc2_w -3903352947910270864
      // cac: lload 2
      // cad: pop2
      // cae: pop2
      // caf: checkcast net/minecraft/class_151
      // cb2: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cb5: athrow
      // cb6: bipush 0
      // cb7: bipush 1
      // cb8: dup
      // cb9: pop2
      // cba: ireturn
   }

   public Setting_68FECE ʵ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 61765914564168
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 365713819869531394
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c6
      // 1d: ldc2_w 366864329465412154
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w 365534473194335414
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 363863746282516582
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w 366864329465412154
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 365197954447627088
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w 365534473194335414
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 4
      // 6b: bipush 5
      // 6c: ixor
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 20211
      // 75: ldc2_w 4089214873663596819
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc_w "<enc:3c809ee7>"
      // 7f: ldc2_w 362616113088413062
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/String
      // 88: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 8b: iload 0
      // 8c: ldc2_w 364665130008186017
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 95: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 98: ldc2_w 366864329465412154
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: putfield org/rusherhack/client/impl/Setting_68FECE.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // a1: bipush 1
      // a2: dup
      // a3: pop2
      // a4: anewarray 67
      // a7: bipush 1
      // a8: dup
      // a9: pop2
      // aa: dup
      // ab: bipush 3
      // ac: bipush 2
      // ad: ishr
      // ae: bipush 1
      // af: dup
      // b0: pop2
      // b1: aload 1
      // b2: ldc2_w 366864329465412154
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: getfield org/rusherhack/client/impl/Setting_68FECE.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // bb: aastore
      // bc: ldc2_w 363063772077637575
      // bf: lload 2
      // c0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 1
      // c6: areturn
   }

   public Setting_68FECE() {
      long var1 = b ^ 140373311424833L;
      short var10001 = 23756;
      long var10002 = 6970433084422775846L ^ var1;
      String var3 = C_86EDD6.p("Ttrreas");
      short var4 = 5437;
      long var10003 = 4520341357543173599L ^ var1;
      this(var3, "Configure the entity types to target");
   }

   public Setting_68FECE(String var1, String var2) {
      long var3 = b ^ 32297047974362L;
      long var9 = -972386388321125744L;
      ͷ();
      int var10002 = 5 >> 3;
      super(var1, var2);
      long var10035 = -969897193139020201L;
      this.Ҁ = null;
      long var10033 = -971721410686855990L;
      this.ȡ = null;
      long var10031 = -965641152565223909L;
      this.Ɖ = null;
      long var10029 = -972084110577312606L;
      this.ѷ = null;
      long var10027 = -969818890203249228L;
      this.ˡ = null;
      long var10025 = -964503743388230540L;
      this.ш = null;
      long var10023 = -969435792528945269L;
      this.Ѩ = null;
      long var10021 = -971897781644445131L;
      this.մ = null;
      long var10019 = -964654236990621041L;
      this.ǥ = null;
      long var10017 = -964000479385682666L;
      this.Ċ = null;
      long var10015 = -971470991502490940L;
      this.Ɏ = null;
      long var10013 = -969638675527993646L;
      this.Ϙ = null;
      long var10011 = -971237813599351384L;
      this.Ɉ = null;
      long var10009 = -970599316954503566L;
      this.ն = null;
      long var10007 = -965689217596049724L;
      this.Ì = null;
      long var10005 = -964324829184572951L;
      this.Ҥ = null;
      boolean var10004 = true;
      long var10003 = -970116358726918196L;
      this.Ë = (boolean)var10002;

      try {
         var9 = -964388901625543807L;
         if (!Setting.ϓ()) {
            d<"Ì">(new int[4], -971952312152118655L, var3);
         }
      } catch (class_151 var6) {
         long var10001 = -972629249009673436L;
         throw c(var6);
      }
   }

   public BooleanSetting ű() {
      long var1 = b ^ 91734887407823L;
      long var10001 = 3719570293257244318L;
      return this.Ѩ;
   }

   public Setting_68FECE ő() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 92372697568040
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4579269220781488030
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 66
      // 17: ldc2_w -4579727772626229704
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/Setting_68FECE.ȡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 20: ifnull 65
      // 23: goto 33
      // 26: ldc2_w -4579369699244070442
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -4579727772626229704
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Setting_68FECE.ȡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d: bipush 4
      // 3e: bipush 5
      // 3f: ixor
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ldc2_w -4580194702981412415
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4c: ldc2_w -4578263239127117257
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 55: goto 65
      // 58: ldc2_w -4579369699244070442
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast net/minecraft/class_151
      // 61: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64: athrow
      // 65: aload 0
      // 66: areturn
   }

   public Setting_68FECE ń() {
      long var1 = b ^ 107912412173593L;
      int var10002 = 3 >> 1;
      int var10004 = 3 >> 1;
      long var10003 = 453187035464051471L;
      this.Ë = (boolean)var10002;
      return this;
   }

   public Setting_68FECE Ϭ(boolean param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 003: ldc2_w 63972899105957
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4612173333129136145
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 011: astore 5
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 5
      // 01a: ifnonnull 06a
      // 01d: ldc2_w -4612803755599399094
      // 020: lload 3
      // 021: pop2
      // 022: pop2
      // 023: getfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 026: ifnull 069
      // 029: goto 039
      // 02c: ldc2_w -4611789748105587109
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w -4620211476546237813
      // 03d: lload 3
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 043: aload 1
      // 044: ldc2_w -4612803755599399094
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: getfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 04d: ldc2_w -4612684817685517891
      // 050: lload 3
      // 051: pop2
      // 052: pop2
      // 053: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 058: pop
      // 059: goto 069
      // 05c: ldc2_w -4611789748105587109
      // 05f: lload 3
      // 060: pop2
      // 061: pop2
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: aload 1
      // 06a: new org/rusherhack/core/setting/BooleanSetting
      // 06d: dup
      // 06e: sipush 2094
      // 071: ldc2_w 411365141556794665
      // 074: lload 3
      // 075: lxor
      // 076: pop2
      // 077: pop
      // 078: ldc_w "Passives"
      // 07b: ldc2_w -4619734278006779925
      // 07e: lload 3
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/String
      // 084: iload 0
      // 085: ldc2_w -4619973025375930804
      // 088: lload 3
      // 089: pop2
      // 08a: pop2
      // 08b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 091: ldc2_w -4612803755599399094
      // 094: lload 3
      // 095: pop2
      // 096: pop2
      // 097: putfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09a: aload 5
      // 09c: ifnonnull 13e
      // 09f: iload 2
      // 0a0: ifeq 116
      // 0a3: goto 0b3
      // 0a6: ldc2_w -4611789748105587109
      // 0a9: lload 3
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast net/minecraft/class_151
      // 0af: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b2: athrow
      // 0b3: new org/rusherhack/core/setting/BooleanSetting
      // 0b6: dup
      // 0b7: sipush 22991
      // 0ba: ldc2_w 6342837437499557062
      // 0bd: lload 3
      // 0be: lxor
      // 0bf: pop2
      // 0c0: pop
      // 0c1: ldc_w "<enc:57a36189>"
      // 0c4: ldc2_w -4619207308700874901
      // 0c7: lload 3
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/String
      // 0cd: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 0d0: bipush 3
      // 0d1: bipush 5
      // 0d2: iand
      // 0d3: dup
      // 0d4: dup
      // 0d5: pop2
      // 0d6: ldc2_w -4619973025375930804
      // 0d9: lload 3
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0df: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0e2: astore 0
      // 0e3: aload 1
      // 0e4: dup
      // 0e5: aload 0
      // 0e6: ldc2_w -4619572383707662352
      // 0e9: lload 3
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: putfield org/rusherhack/client/impl/Setting_68FECE.ǥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ef: ldc2_w -4612803755599399094
      // 0f2: lload 3
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f8: bipush 5
      // 0f9: bipush 2
      // 0fa: ishr
      // 0fb: dup
      // 0fc: dup
      // 0fd: pop2
      // 0fe: anewarray 67
      // 101: bipush 1
      // 102: dup
      // 103: pop2
      // 104: dup
      // 105: bipush 3
      // 106: bipush 2
      // 107: ishr
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: aload 0
      // 10c: aastore
      // 10d: ldc2_w -4619322600822635222
      // 110: lload 3
      // 111: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: aload 1
      // 117: bipush 2
      // 118: bipush 3
      // 119: ixor
      // 11a: dup
      // 11b: dup
      // 11c: pop2
      // 11d: anewarray 67
      // 120: bipush 1
      // 121: dup
      // 122: pop2
      // 123: dup
      // 124: bipush 3
      // 125: bipush 2
      // 126: ishr
      // 127: bipush 1
      // 128: dup
      // 129: pop2
      // 12a: aload 1
      // 12b: ldc2_w -4612803755599399094
      // 12e: lload 3
      // 12f: pop2
      // 130: pop2
      // 131: getfield org/rusherhack/client/impl/Setting_68FECE.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 134: aastore
      // 135: ldc2_w -4619322600822635222
      // 138: lload 3
      // 139: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 1
      // 13f: areturn
   }

   public Setting_68FECE ӿ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 55799219134624
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3745671469502397418
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c3
      // 1d: ldc2_w 3742782813030365096
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.Ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w 3745492104809241182
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 3739323275290396302
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w 3742782813030365096
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 3745159847751706040
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w 3745492104809241182
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 4
      // 6b: bipush 5
      // 6c: ixor
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 25493
      // 75: ldc2_w 6300543148269662869
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc_w "EndCrystals"
      // 7f: ldc2_w 3739782882222818286
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/String
      // 88: iload 0
      // 89: ldc2_w 3740107084404570697
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 92: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 95: ldc2_w 3742782813030365096
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: putfield org/rusherhack/client/impl/Setting_68FECE.Ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: anewarray 67
      // a4: bipush 1
      // a5: dup
      // a6: pop2
      // a7: dup
      // a8: bipush 5
      // a9: bipush 3
      // aa: ishr
      // ab: bipush 1
      // ac: dup
      // ad: pop2
      // ae: aload 1
      // af: ldc2_w 3742782813030365096
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: getfield org/rusherhack/client/impl/Setting_68FECE.Ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // b8: aastore
      // b9: ldc2_w 3738504463435368751
      // bc: lload 2
      // bd: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: aload 1
      // c3: areturn
   }

   public boolean ɚ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 49587377248072
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 293670749412150274
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 292811903954004528
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Setting_68FECE.ѷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c: aload 3
      // 1d: ifnonnull 4d
      // 20: ifnull c7
      // 23: goto 33
      // 26: ldc2_w 293497720328187318
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 292811903954004528
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Setting_68FECE.ѷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d: goto 4d
      // 40: ldc2_w 293497720328187318
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: ldc2_w 293916354753271774
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/core/setting/Setting.isHidden ()Z
      // 56: aload 3
      // 57: ifnonnull cb
      // 5a: ifne c7
      // 5d: goto 6d
      // 60: ldc2_w 293497720328187318
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 0
      // 6e: ldc2_w 292811903954004528
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: getfield org/rusherhack/client/impl/Setting_68FECE.ѷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 77: ldc2_w 290484325186856135
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 80: checkcast java/lang/Boolean
      // 83: ldc2_w 291475796004305040
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 8c: aload 3
      // 8d: ifnonnull cb
      // 90: goto a0
      // 93: ldc2_w 293497720328187318
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: ifeq c7
      // a3: goto b3
      // a6: ldc2_w 293497720328187318
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: checkcast net/minecraft/class_151
      // af: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b2: athrow
      // b3: bipush 2
      // b4: bipush 3
      // b5: ixor
      // b6: dup
      // b7: dup
      // b8: pop2
      // b9: ireturn
      // ba: ldc2_w 293497720328187318
      // bd: lload 1
      // be: pop2
      // bf: pop2
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: bipush 0
      // c8: bipush 1
      // c9: dup
      // ca: pop2
      // cb: ireturn
   }

   public Setting_68FECE ʑ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 99899379599245
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6113113398523403463
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6109484915572074430
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Setting_68FECE.Ҥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: aload 4
      // 23: ifnonnull 90
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w 6113567628507561331
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 6109650564312900003
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w 6109484915572074430
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ҥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 6112531955669107349
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w 6113567628507561331
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: new org/rusherhack/core/setting/BooleanSetting
      // 6c: dup
      // 6d: sipush 19160
      // 70: ldc2_w 2059004472808291578
      // 73: lload 2
      // 74: lxor
      // 75: pop2
      // 76: pop
      // 77: ldc_w "IgnoreNamed"
      // 7a: ldc2_w 6109987025821115587
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast java/lang/String
      // 83: iload 0
      // 84: ldc2_w 6109959691510570340
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 90: astore 0
      // 91: bipush 3
      // 92: bipush 1
      // 93: ishr
      // 94: aload 1
      // 95: dup_x1
      // 96: aload 0
      // 97: ldc2_w 6109484915572074430
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: putfield org/rusherhack/client/impl/Setting_68FECE.Ҥ Lorg/rusherhack/core/setting/BooleanSetting;
      // a0: bipush 1
      // a1: dup
      // a2: pop2
      // a3: anewarray 67
      // a6: bipush 1
      // a7: dup
      // a8: pop2
      // a9: dup
      // aa: bipush 3
      // ab: bipush 4
      // ac: iand
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: aload 0
      // b1: aastore
      // b2: ldc2_w 6110468134931361282
      // b5: lload 2
      // b6: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: aload 1
      // bc: areturn
   }

   public BooleanSetting Ԙ() {
      long var1 = b ^ 110902226862392L;
      long var10001 = -3285303193171853643L;
      return this.Ҁ;
   }

   public Setting_68FECE ǧ(BooleanSupplier var1) {
      return (Setting_68FECE)super.setVisibility(var1);
   }

   public Setting_68FECE Ҷ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 62340413360685
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1834731234179305831
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c6
      // 1d: ldc2_w 1833952043598227763
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.Ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w 1835114819439325395
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 1831193425913572355
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w 1833952043598227763
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w 1834215214381846325
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w 1835114819439325395
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 3
      // 6b: bipush 5
      // 6c: iand
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 30041
      // 75: ldc2_w 331107028316016349
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc_w "<enc:443ec909>"
      // 7f: ldc2_w 1832197525858394595
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/String
      // 88: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 8b: iload 0
      // 8c: ldc2_w 1831431911667929284
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 95: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 98: ldc2_w 1833952043598227763
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: putfield org/rusherhack/client/impl/Setting_68FECE.Ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // a1: bipush 1
      // a2: dup
      // a3: pop2
      // a4: anewarray 67
      // a7: bipush 1
      // a8: dup
      // a9: pop2
      // aa: dup
      // ab: bipush 3
      // ac: bipush 4
      // ad: iand
      // ae: bipush 1
      // af: dup
      // b0: pop2
      // b1: aload 1
      // b2: ldc2_w 1833952043598227763
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: getfield org/rusherhack/client/impl/Setting_68FECE.Ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // bb: aastore
      // bc: ldc2_w 1832081098987021218
      // bf: lload 2
      // c0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 1
      // c6: areturn
   }

   public Setting_68FECE ξ(Runnable var1) {
      long var2 = b ^ 57499676137465L;
      Setting_68FECE var4 = this;
      long var10001 = -4276711493834370271L;
      List var10000 = this.getAllSubSettings();
      var10001 = -4270724287932820311L;
      Iterator var6;
      Iterator var7 = var6 = var10000.iterator();

      try {
         while (true) {
            var10001 = -4276867565893330439L;
            if (!var7.hasNext()) {
               return var4;
            }

            var10001 = -4277517367082371954L;
            Setting var8 = (Setting)var6.next();
            long var10002 = -4269545697292631826L;
            var8.onChange(var1);
            var7 = var6;
         }
      } catch (class_151 var5) {
         var10001 = -4277381921852838649L;
         throw c(var5);
      }
   }

   public Setting_68FECE ŕ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 120306851673590
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1824780765044691268
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c3
      // 1d: ldc2_w -1825139665497574818
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.ն Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w -1824812249955070200
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -1823147088653708328
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w -1825139665497574818
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.ն Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w -1824198791721307922
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w -1824812249955070200
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 3
      // 6b: bipush 1
      // 6c: ishr
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 215
      // 75: ldc2_w 3860618292253115532
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc_w "Projectiles"
      // 7f: ldc2_w -1823888153368291656
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/String
      // 88: iload 0
      // 89: ldc2_w -1823438574380257505
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 92: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 95: ldc2_w -1825139665497574818
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: putfield org/rusherhack/client/impl/Setting_68FECE.ն Lorg/rusherhack/core/setting/BooleanSetting;
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: anewarray 67
      // a4: bipush 1
      // a5: dup
      // a6: pop2
      // a7: dup
      // a8: bipush 5
      // a9: bipush 3
      // aa: ishr
      // ab: bipush 1
      // ac: dup
      // ad: pop2
      // ae: aload 1
      // af: ldc2_w -1825139665497574818
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: getfield org/rusherhack/client/impl/Setting_68FECE.ն Lorg/rusherhack/core/setting/BooleanSetting;
      // b8: aastore
      // b9: ldc2_w -1821835979048231815
      // bc: lload 2
      // bd: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: aload 1
      // c3: areturn
   }

   public Setting_68FECE ū(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 48709434547072
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8585177375071223606
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c3
      // 1d: ldc2_w -8591425833293215924
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w -8585347655645339266
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -8591565958888194642
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w -8591425833293215924
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w -8585719084947972456
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w -8585347655645339266
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 4
      // 6b: bipush 5
      // 6c: ixor
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 23253
      // 75: ldc2_w 3443515876755239155
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc_w "Neutrals"
      // 7f: ldc2_w -8591040402737071922
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/String
      // 88: iload 0
      // 89: ldc2_w -8590729122228829847
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 92: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 95: ldc2_w -8591425833293215924
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: putfield org/rusherhack/client/impl/Setting_68FECE.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: anewarray 67
      // a4: bipush 1
      // a5: dup
      // a6: pop2
      // a7: dup
      // a8: bipush 3
      // a9: bipush 4
      // aa: iand
      // ab: bipush 1
      // ac: dup
      // ad: pop2
      // ae: aload 1
      // af: ldc2_w -8591425833293215924
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: getfield org/rusherhack/client/impl/Setting_68FECE.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // b8: aastore
      // b9: ldc2_w -8592365671022677489
      // bc: lload 2
      // bd: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: aload 1
      // c3: areturn
   }

   public Setting_68FECE Ә(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 03: ldc2_w 127760366331521
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -731260073461695029
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull c6
      // 1d: ldc2_w -737948598354759265
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Setting_68FECE.Ì Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ifnull 69
      // 29: goto 39
      // 2c: ldc2_w -730726954590954369
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -736910043396833105
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 43: aload 1
      // 44: ldc2_w -737948598354759265
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Setting_68FECE.Ì Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d: ldc2_w -731767299288521831
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 58: pop
      // 59: goto 69
      // 5c: ldc2_w -730726954590954369
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aload 1
      // 6a: bipush 5
      // 6b: bipush 2
      // 6c: ishr
      // 6d: aload 1
      // 6e: new org/rusherhack/core/setting/BooleanSetting
      // 71: dup
      // 72: sipush 3748
      // 75: ldc2_w 5011492928233298306
      // 78: lload 2
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc_w "<enc:6ed238c2>"
      // 7f: ldc2_w -738298480923882161
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast java/lang/String
      // 88: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 8b: iload 0
      // 8c: ldc2_w -736689152149816216
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 95: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 98: ldc2_w -737948598354759265
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: putfield org/rusherhack/client/impl/Setting_68FECE.Ì Lorg/rusherhack/core/setting/BooleanSetting;
      // a1: bipush 1
      // a2: dup
      // a3: pop2
      // a4: anewarray 67
      // a7: bipush 1
      // a8: dup
      // a9: pop2
      // aa: dup
      // ab: bipush 3
      // ac: bipush 2
      // ad: ishr
      // ae: bipush 1
      // af: dup
      // b0: pop2
      // b1: aload 1
      // b2: ldc2_w -737948598354759265
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: getfield org/rusherhack/client/impl/Setting_68FECE.Ì Lorg/rusherhack/core/setting/BooleanSetting;
      // bb: aastore
      // bc: ldc2_w -738431400307994866
      // bf: lload 2
      // c0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 1
      // c6: areturn
   }

   public Setting_68FECE ό(boolean param1, boolean param2, boolean param3, boolean param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Setting_68FECE.b J
      // 003: ldc2_w 128471372302586
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 1990883767369159600
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Setting_68FECE.ͷ ()[I
      // 013: astore 8
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: aload 8
      // 01c: ifnonnull 072
      // 01f: ldc2_w 1993496097806104439
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 029: ifnull 071
      // 02c: goto 03d
      // 02f: ldc2_w 1990854223479140868
      // 032: lload 6
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 1
      // 03e: ldc2_w 1999308868951797460
      // 041: lload 6
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual org/rusherhack/core/setting/Setting.getSubSettings ()Ljava/util/List;
      // 048: aload 1
      // 049: ldc2_w 1993496097806104439
      // 04c: lload 6
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 053: ldc2_w 1991503003528187362
      // 056: lload 6
      // 058: pop2
      // 059: pop2
      // 05a: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 05f: pop
      // 060: goto 071
      // 063: ldc2_w 1990854223479140868
      // 066: lload 6
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: aload 1
      // 072: new org/rusherhack/core/setting/BooleanSetting
      // 075: dup
      // 076: sipush 29355
      // 079: ldc2_w 6054364030406052852
      // 07c: lload 6
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc_w "<enc:5c96d290>"
      // 084: ldc2_w 1997919950036050740
      // 087: lload 6
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast java/lang/String
      // 08e: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 091: iload 0
      // 092: ldc2_w 1998967063841542675
      // 095: lload 6
      // 097: pop2
      // 098: pop2
      // 099: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 09f: ldc2_w 1993496097806104439
      // 0a2: lload 6
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: putfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a9: iload 2
      // 0aa: aload 8
      // 0ac: ifnonnull 12a
      // 0af: ifeq 129
      // 0b2: goto 0c3
      // 0b5: ldc2_w 1990854223479140868
      // 0b8: lload 6
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: new org/rusherhack/core/setting/BooleanSetting
      // 0c6: dup
      // 0c7: sipush 1885
      // 0ca: ldc2_w 8454049081810796054
      // 0cd: lload 6
      // 0cf: lxor
      // 0d0: pop2
      // 0d1: pop
      // 0d2: ldc_w "Self"
      // 0d5: ldc2_w 1998515010545544116
      // 0d8: lload 6
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast java/lang/String
      // 0df: bipush 2
      // 0e0: bipush 5
      // 0e1: iand
      // 0e2: bipush 1
      // 0e3: dup
      // 0e4: pop2
      // 0e5: ldc2_w 1998967063841542675
      // 0e8: lload 6
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ef: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0f2: astore 0
      // 0f3: aload 1
      // 0f4: ldc2_w 1993496097806104439
      // 0f7: lload 6
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0fe: bipush 3
      // 0ff: bipush 5
      // 100: iand
      // 101: dup
      // 102: dup
      // 103: pop2
      // 104: anewarray 67
      // 107: bipush 1
      // 108: dup
      // 109: pop2
      // 10a: dup
      // 10b: bipush 5
      // 10c: bipush 3
      // 10d: ishr
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: aload 0
      // 112: aastore
      // 113: ldc2_w 1998349633073914229
      // 116: lload 6
      // 118: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: aload 1
      // 11e: aload 0
      // 11f: ldc2_w 1991621285541494250
      // 122: lload 6
      // 124: pop2
      // 125: pop2
      // 126: putfield org/rusherhack/client/impl/Setting_68FECE.ȡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 129: iload 3
      // 12a: aload 8
      // 12c: ifnonnull 1ae
      // 12f: ifeq 1ac
      // 132: goto 143
      // 135: ldc2_w 1990854223479140868
      // 138: lload 6
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: new org/rusherhack/core/setting/BooleanSetting
      // 146: dup
      // 147: sipush 11989
      // 14a: ldc2_w 2547778883390871425
      // 14d: lload 6
      // 14f: lxor
      // 150: pop2
      // 151: pop
      // 152: ldc_w "<enc:35853c37>"
      // 155: ldc2_w 1997919950036050740
      // 158: lload 6
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/String
      // 15f: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 162: bipush 5
      // 163: bipush 2
      // 164: ishr
      // 165: dup
      // 166: dup
      // 167: pop2
      // 168: ldc2_w 1998967063841542675
      // 16b: lload 6
      // 16d: pop2
      // 16e: pop2
      // 16f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 172: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 175: astore 0
      // 176: aload 1
      // 177: ldc2_w 1993496097806104439
      // 17a: lload 6
      // 17c: pop2
      // 17d: pop2
      // 17e: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 181: bipush 3
      // 182: bipush 5
      // 183: iand
      // 184: dup
      // 185: dup
      // 186: pop2
      // 187: anewarray 67
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: dup
      // 18e: bipush 3
      // 18f: bipush 3
      // 190: ixor
      // 191: bipush 1
      // 192: dup
      // 193: pop2
      // 194: aload 0
      // 195: aastore
      // 196: ldc2_w 1998349633073914229
      // 199: lload 6
      // 19b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: aload 1
      // 1a1: aload 0
      // 1a2: ldc2_w 1997685063990982459
      // 1a5: lload 6
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: putfield org/rusherhack/client/impl/Setting_68FECE.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ac: iload 4
      // 1ae: aload 8
      // 1b0: ifnonnull 298
      // 1b3: ifeq 296
      // 1b6: goto 1c7
      // 1b9: ldc2_w 1990854223479140868
      // 1bc: lload 6
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast net/minecraft/class_151
      // 1c3: invokestatic org/rusherhack/client/impl/Setting_68FECE.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c6: athrow
      // 1c7: new org/rusherhack/core/setting/BooleanSetting
      // 1ca: dup
      // 1cb: sipush 25054
      // 1ce: ldc2_w 7556001099506145428
      // 1d1: lload 6
      // 1d3: lxor
      // 1d4: pop2
      // 1d5: pop
      // 1d6: ldc_w "PrioritizeEnemies"
      // 1d9: ldc2_w 1998515010545544116
      // 1dc: lload 6
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast java/lang/String
      // 1e3: bipush 2
      // 1e4: bipush 3
      // 1e5: ixor
      // 1e6: dup
      // 1e7: dup
      // 1e8: pop2
      // 1e9: ldc2_w 1998967063841542675
      // 1ec: lload 6
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1f3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1f6: astore 0
      // 1f7: new org/rusherhack/core/setting/BooleanSetting
      // 1fa: dup
      // 1fb: sipush 2294
      // 1fe: ldc2_w 562766758439727533
      // 201: lload 6
      // 203: lxor
      // 204: pop2
      // 205: pop
      // 206: ldc_w "<enc:20865ff2>"
      // 209: ldc2_w 1997919950036050740
      // 20c: lload 6
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast java/lang/String
      // 213: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 216: bipush 5
      // 217: bipush 3
      // 218: ishr
      // 219: bipush 1
      // 21a: dup
      // 21b: pop2
      // 21c: ldc2_w 1998967063841542675
      // 21f: lload 6
      // 221: pop2
      // 222: pop2
      // 223: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 226: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 229: astore 2
      // 22a: aload 1
      // 22b: ldc2_w 1993496097806104439
      // 22e: lload 6
      // 230: pop2
      // 231: pop2
      // 232: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 235: bipush 3
      // 236: bipush 1
      // 237: ishr
      // 238: dup
      // 239: dup
      // 23a: pop2
      // 23b: anewarray 67
      // 23e: bipush 1
      // 23f: dup
      // 240: pop2
      // 241: dup
      // 242: bipush 5
      // 243: bipush 3
      // 244: ishr
      // 245: bipush 1
      // 246: dup
      // 247: pop2
      // 248: aload 0
      // 249: aastore
      // 24a: ldc2_w 1998349633073914229
      // 24d: lload 6
      // 24f: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 1
      // 255: dup
      // 256: aload 0
      // 257: ldc2_w 1991188213819782530
      // 25a: lload 6
      // 25c: pop2
      // 25d: pop2
      // 25e: putfield org/rusherhack/client/impl/Setting_68FECE.ѷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 261: ldc2_w 1991188213819782530
      // 264: lload 6
      // 266: pop2
      // 267: pop2
      // 268: getfield org/rusherhack/client/impl/Setting_68FECE.ѷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26b: bipush 4
      // 26c: bipush 5
      // 26d: ixor
      // 26e: dup
      // 26f: dup
      // 270: pop2
      // 271: anewarray 67
      // 274: bipush 1
      // 275: dup
      // 276: pop2
      // 277: dup
      // 278: bipush 2
      // 279: bipush 5
      // 27a: iand
      // 27b: bipush 1
      // 27c: dup
      // 27d: pop2
      // 27e: aload 2
      // 27f: aastore
      // 280: ldc2_w 1998349633073914229
      // 283: lload 6
      // 285: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: aload 1
      // 28b: aload 2
      // 28c: ldc2_w 1993664566447844500
      // 28f: lload 6
      // 291: pop2
      // 292: pop2
      // 293: putfield org/rusherhack/client/impl/Setting_68FECE.ˡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 296: iload 5
      // 298: ifeq 301
      // 29b: new org/rusherhack/core/setting/BooleanSetting
      // 29e: dup
      // 29f: sipush 10794
      // 2a2: ldc2_w 7002673045411369844
      // 2a5: lload 6
      // 2a7: lxor
      // 2a8: pop2
      // 2a9: pop
      // 2aa: ldc_w "IgnoreCreative"
      // 2ad: ldc2_w 1998515010545544116
      // 2b0: lload 6
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast java/lang/String
      // 2b7: bipush 3
      // 2b8: bipush 1
      // 2b9: ishr
      // 2ba: dup
      // 2bb: dup
      // 2bc: pop2
      // 2bd: ldc2_w 1998967063841542675
      // 2c0: lload 6
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2c7: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2ca: astore 0
      // 2cb: aload 1
      // 2cc: ldc2_w 1993496097806104439
      // 2cf: lload 6
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2d6: bipush 3
      // 2d7: bipush 1
      // 2d8: ishr
      // 2d9: dup
      // 2da: dup
      // 2db: pop2
      // 2dc: anewarray 67
      // 2df: bipush 1
      // 2e0: dup
      // 2e1: pop2
      // 2e2: dup
      // 2e3: bipush 5
      // 2e4: bipush 3
      // 2e5: ishr
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: aload 0
      // 2ea: aastore
      // 2eb: ldc2_w 1998349633073914229
      // 2ee: lload 6
      // 2f0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: aload 1
      // 2f6: aload 0
      // 2f7: ldc2_w 1998768598039901524
      // 2fa: lload 6
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: putfield org/rusherhack/client/impl/Setting_68FECE.ш Lorg/rusherhack/core/setting/BooleanSetting;
      // 301: aload 1
      // 302: bipush 3
      // 303: bipush 1
      // 304: ishr
      // 305: dup
      // 306: dup
      // 307: pop2
      // 308: anewarray 67
      // 30b: bipush 1
      // 30c: dup
      // 30d: pop2
      // 30e: dup
      // 30f: bipush 5
      // 310: bipush 3
      // 311: ishr
      // 312: bipush 1
      // 313: dup
      // 314: pop2
      // 315: aload 1
      // 316: ldc2_w 1993496097806104439
      // 319: lload 6
      // 31b: pop2
      // 31c: pop2
      // 31d: getfield org/rusherhack/client/impl/Setting_68FECE.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 320: aastore
      // 321: ldc2_w 1998349633073914229
      // 324: lload 6
      // 326: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Setting_68FECE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 1
      // 32c: areturn
   }

   public static void ȫ(int[] var0) {
      ʟ = var0;
   }

   public static int[] ͷ() {
      return ʟ;
   }

   static {
      long var9 = b ^ 23294246075495L;
      d();
      d<"Ì">(null, -5818678250697853124L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[18];
      int var5 = 0;
      String var4 = "&¨\u0099Eë\tÖ®æ\"Iæ¬´wI\u0016P\u0084XÜ9\u0083\u0002 ,e\"ÖÖûÉ(\u000e¨\u0004\u008cf5j\u001bºâ0N\u009a=k\u009dñ6\u0092z¶\u0007ÿì îao\u0099dµî\u0093SK¾|\n\u0097ÊU{²,\td\u00838éMv5Yº¥\u00ad;@îÑ\u0082Ì:áÀs÷¼\u007f5í»:õzÚÌ\u00892×å\u0089¶ägyðg\u0013\u007f\u0017%\u0083X\u000bæEQ\u0081Å\u0094\r¯&\u009d\u008c@ñ pË¾ú@ÇøïîÑ\u0095\u001f\u0083 -Q#¶¼\u0010\u001b\nQ:\u0019JrXMÜq=x¶\u0012uN\f±\u0012¢\u0082EõPz\u0010\u0012ù\u0098\u0006ð-óc\u00ad\u00105ñf<Ë\u0092\u0018ìï\u0084n\u0089\u0015JºÖ¿ ¹÷\u009e/+ò\u0001®»\u0099\u0012\u0084\u008f\u0010óv\u008bi\u0003\u0007ÀÄNs_>wº*{\u0010aöV_8§ñÁE=\u0083\u00032¬Ï\u0099 ä};¥\u008e¯Ýë©\\r\u009a¡u÷Ð0\u008a\fý\u009b%Î\u0013\r)S8X\u000fb/ \u0092Öf!ûO¯,¯y>îÅ\u0099\u000bä\u000e:1åR6æ\u0090ë±æÅ48\u008e\u0006\u0010ª\u008dØ\u0011\u001dÛõ\u000e\u008a!¬\u009e\\6Mh B\u0005Kt´[\u0012&\u000b2\u0087xê\u0081«bl©R\u007fh\u009dÌÏPö\u0017\u000f\u0006\u0099\u0017è \u009ci.àaÿ]áîê§\u0011\u000b´$\u0096v\u009cÄ\u0085ìU\u0085¼\u0091²Ë¶Ã¦ºv \u0090bú\u009b_\u001d§\u0004_ë¯z÷fk»<÷\u009añ-\u0099;/©óh\u0011%v\u0087É\u0018\u0006ØºÝÙåòÇ ·ô\b\u0085\u000fÀÑ\u0013\u0097D×Î,Mj";
      int var6 = "&¨\u0099Eë\tÖ®æ\"Iæ¬´wI\u0016P\u0084XÜ9\u0083\u0002 ,e\"ÖÖûÉ(\u000e¨\u0004\u008cf5j\u001bºâ0N\u009a=k\u009dñ6\u0092z¶\u0007ÿì îao\u0099dµî\u0093SK¾|\n\u0097ÊU{²,\td\u00838éMv5Yº¥\u00ad;@îÑ\u0082Ì:áÀs÷¼\u007f5í»:õzÚÌ\u00892×å\u0089¶ägyðg\u0013\u007f\u0017%\u0083X\u000bæEQ\u0081Å\u0094\r¯&\u009d\u008c@ñ pË¾ú@ÇøïîÑ\u0095\u001f\u0083 -Q#¶¼\u0010\u001b\nQ:\u0019JrXMÜq=x¶\u0012uN\f±\u0012¢\u0082EõPz\u0010\u0012ù\u0098\u0006ð-óc\u00ad\u00105ñf<Ë\u0092\u0018ìï\u0084n\u0089\u0015JºÖ¿ ¹÷\u009e/+ò\u0001®»\u0099\u0012\u0084\u008f\u0010óv\u008bi\u0003\u0007ÀÄNs_>wº*{\u0010aöV_8§ñÁE=\u0083\u00032¬Ï\u0099 ä};¥\u008e¯Ýë©\\r\u009a¡u÷Ð0\u008a\fý\u009b%Î\u0013\r)S8X\u000fb/ \u0092Öf!ûO¯,¯y>îÅ\u0099\u000bä\u000e:1åR6æ\u0090ë±æÅ48\u008e\u0006\u0010ª\u008dØ\u0011\u001dÛõ\u000e\u008a!¬\u009e\\6Mh B\u0005Kt´[\u0012&\u000b2\u0087xê\u0081«bl©R\u007fh\u009dÌÏPö\u0017\u000f\u0006\u0099\u0017è \u009ci.àaÿ]áîê§\u0011\u000b´$\u0096v\u009cÄ\u0085ìU\u0085¼\u0091²Ë¶Ã¦ºv \u0090bú\u009b_\u001d§\u0004_ë¯z÷fk»<÷\u009añ-\u0099;/©óh\u0011%v\u0087É\u0018\u0006ØºÝÙåòÇ ·ô\b\u0085\u000fÀÑ\u0013\u0097D×Î,Mj"
         .length();
      char var3 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     i = var7;
                     j = new String[18];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "=;ç¬Ug\u0007öñ|Ø@2<c¬C\u008cu¥¿¸\u0001\u001bvÚ}·\fR NÝ\tâ\u009a\u008b\u001d3É\u0018£KW\u000e°Î\"#ëtâ¬Ý\u001e\u00ad§ìü,\u0089Õk\u0003)";
                  var6 = "=;ç¬Ug\u0007öñ|Ø@2<c¬C\u008cu¥¿¸\u0001\u001bvÚ}·\fR NÝ\tâ\u009a\u008b\u001d3É\u0018£KW\u000e°Î\"#ëtâ¬Ý\u001e\u00ad§ìü,\u0089Õk\u0003)"
                     .length();
                  var3 = '(';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8937;
      if (j[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])k.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Setting_68FECE", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = i[var5].getBytes("ISO-8859-1");
         j[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return j[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Setting_68FECE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 54;
               case 2 -> 36;
               case 3 -> 28;
               case 4 -> 44;
               case 5 -> 41;
               case 6 -> 7;
               case 7 -> 52;
               case 8 -> 40;
               case 9 -> 46;
               case 10 -> 32;
               case 11 -> 26;
               case 12 -> 30;
               case 13 -> 62;
               case 14 -> 24;
               case 15 -> 50;
               case 16 -> 20;
               case 17 -> 14;
               case 18 -> 22;
               case 19 -> 19;
               case 20 -> 15;
               case 21 -> 25;
               case 22 -> 11;
               case 23 -> 53;
               case 24 -> 34;
               case 25 -> 48;
               case 26 -> 47;
               case 27 -> 0;
               case 28 -> 5;
               case 29 -> 8;
               case 30 -> 13;
               case 31 -> 59;
               case 32 -> 38;
               case 33 -> 63;
               case 34 -> 6;
               case 35 -> 55;
               case 36 -> 49;
               case 37 -> 27;
               case 38 -> 42;
               case 39 -> 56;
               case 40 -> 39;
               case 41 -> 23;
               case 42 -> 61;
               case 43 -> 2;
               case 44 -> 60;
               case 45 -> 9;
               case 46 -> 43;
               case 47 -> 12;
               case 48 -> 1;
               case 49 -> 35;
               case 50 -> 45;
               case 51 -> 57;
               case 52 -> 3;
               case 53 -> 33;
               case 54 -> 31;
               case 55 -> 18;
               case 56 -> 58;
               case 57 -> 51;
               case 58 -> 21;
               case 59 -> 17;
               case 60 -> 37;
               case 61 -> 10;
               case 62 -> 29;
               default -> 4;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      n[0] = "+kVy~G7qT%dS'r\u001f4c@!7B2xF-wVy_W0mX9k";
      n[1] = "|;.eb\u0017U\u00022\u007f`KO\u0016\"|+ZH\u0005$9v\\S\u0003(yb\u0017t\u00125clW@L";
      n[2] = void.class;
      o[2] = "java/lang/Void";
      n[3] = "\u0005<\u0014 #l\u0019&\u0016|9x\t%]m=p\u000f \u0007 8t\u001a\"]Ά";
      n[4] = ";uM\u00075?0z\\HH'#}U\u0001";
      n[5] = "Y4\u0001gGlG<\u001b(%p@!";
      n[6] = "^+j6nAU${y\u0002B[&y6.";
      n[7] = boolean.class;
      o[7] = "java/lang/Boolean";
      n[8] = "Rp=>\n\u0019Nj?b\u0010\r^its\u0014\u0005Xl.>\u0011\u0001Mntȗ";
      n[9] = "0\t";
      n[10] = "\u0010D\u000e\u0015DE\u0010D\u0019IHJ\n\u000f\u0019WH_\r~K\u000e\u0018";
      n[11] = "Ed$\ru\u001fY~&Qo\u000bI}m@h\u0018O80Fs\u001eCx$\rE\u0005Ez&Bi9Ob7Ji\r";
      n[12] = "8Eb=~\u001a3Jsr\u001f\u00148Aw(";
      n[13] = "u0\u001aZ'<k8\u0000\u0015o<q2\u0018Rf'1\u0013\u0003Te,~??Ny9s8\tI";
      n[14] = "#\u0001S\\rO(\u000eB\u0013\u000eV'\u000eD_0F";
      n[15] = "ROS0Q\nNUQlK\u001e^V\u001a}O\u0016XS@0B\u000fT\u0013Aw\r\bTSPqTQ^RZjF\u0007I\u0013wqM\u000bXE@_@\u000bTRZ";
      n[16] = "W:9!C>I2#n$?X).4\u00029";
      n[17] = "\u001dk";
      n[18] = "<\u000b\u0010]^Q \u0011\u0012\u0001DE0\u0012Y\u0010@M6\u0017\u0003]ʊ";
      n[19] = "\u000f\u0010\u001e^\u001d8\u000f\u0010\t\u0002\u00117\u0015[\t\u001c\u0011\"\u0012*]DF";
      n[20] = "C]X<W&C]O`[)Y\u0016O~[<^g\u001d \u0003x";
      n[21] = "\u0006G\u001b`H\u000b\u001a]\u0019<R\u001f\n^R-V\u0017\f[\b`[\u000e\u0000\u001b.;I\u0016\fG4/Y\u0015(e5";
      n[22] = "23_\nGp.)]V]d>*\u0016GYl8/L\nTu4oK]Fq8,\u0016a[q45QAF";
      n[23] = "5\f^^\u001a\u001e5\fI\u0002\u0016\u0011/GI\u001c\u0016\u0004(6\u0019AG";
      n[24] = "g!w\r@\u0014{;uQZ\u0000k8>@^\bm=d\rS\u0011a}cZA\u0015m>>j`\u0004d2dJ]\u000fE2~BU\u0004z";
      n[25] = "4\u0019\u0013~484\u0019\u0004\"87.R\u0004<8\")#Vcih";
      n[26] = "B!\u0010:?\u0007B!\u0007f3\bXj\u0007x3\u001d_\u001bU'`_";
      n[27] = "+T/{:8+T8'671\u001f896\"6njcbf";
      n[28] = "\u0013`\u0001!*J\u0013`\u0016}&E\t+\u0016c&P\u000eZG:q\u0012";
      n[29] = "lw?e\u001frlw(9\u0013}v<('\u0013hqM}{@.";
      n[30] = "0G_m}|0GH1qs*\fH/qf-}\u001as%-m";
      n[31] = "@\u0019x^\u0006m@\u0019o\u0002\nbZRo\u001c\nw]#=DR2";
      n[32] = "X^x1\u0000lDDzm\u001axTG1|\u001epRBk1\u0013i^\u0002Xs\u001d{V@l";
      n[33] = "/p$\u001987z&oVQĩD+%_8r:}(\u0001:\n";
      n[34] = "R\u0006\u0002rY`W[\u001f\u001d_kWl\u0006wmjGK\u001a{Y|;\u000eE~K=C\t\u0006`F\u0007\u0002H\u0000{J}\\^Cb6";
      n[35] = "L#\rOgYKuJ\n\u0003BM3\u0017\u0010op\u001d\u007fJK\u0003JK0I\rf\u001dJ2Nw";
      n[36] = "\u001e#T\u0007\"=\u001a \\\f@.$'\u0019\u0018|/IvX\u001f.V\u001f!]]9;N`Z\u000f@";
      n[37] = "3|RfTW6!O\tT]&\u0013BmF]Z}NcT\f<<\u0012cV0";
      n[38] = "`WY\u001e\u001f2<FS\u0010}Ķ]\u001aX\u0018\u0014-#LUF\u0016U`WY\u001e\u001f2<FS\u0010}";
      n[39] = "w\u0001:\u0013_N+\u00100\u001d=ǆJ@1AF[/N1V\u0002)w\u0001:\u0013_N+\u00100\u001d=";
      n[40] = "JeHlU\u0001\u0016tBb7ǧw%Gh\u000f\\\u0006l\u001a/Q";
      n[41] = "6da\"\u0017#juk,u\u0080\u000b$n&M~zm3a\u0013";
      n[42] = "Y\u0018`uji[AmwWhLnq1+s^LY+=\tZCcr-l\rBauW4\u0007\u0010u4)b\nNwL";
      n[43] = "\u0013gk>NiN\u007f4mprHjio\u0019~qdi\u007f\u001d\u0018\u0012=5k\bfD0kip";
      n[44] = "7\u000bG\u001c\tC1P\u0017\u0011t\u001cp\u0003\fD\b\u001avn\u001c\u0012\u0019\u00075T\u001a_O\u001f\f";
      n[45] = "Sy:0\u0006ZP%)9cT_>7>\u000ff\f{g`c\f\u0002z>!\u001dZ\u000f$<Y";
      n[46] = "n\u0017\u0007=Y;2\u0006\r3;ҫSZ\u0006;R$-\f\u000beP\\n\u0017\u0007=Y;2\u0006\r3;";
      n[47] = "\u001a^I\\Ka\u001f\u0003T3ǀ\u0006N_\bZ\\x\u0018RVX$?\f\u0014VO^a\u001aWO3";
      n[48] = "sUDTO>.CQ@4;|@\\UX\t/\f\f\r\u0004^,\f\u0004[L z\u0001ZY4";
      n[49] = "MDV\u0013~\u0015\u0011U\\\u001d\u001cŰp\u0004Y\u0017$H\u0001M\u0004Pz";
      n[50] = "~\u001c\u000e\u000ea\u0004{A\u0013aԏc*\u001dO\bv\u001d|\u0010\u0011\n\u000e";
      n[51] = "\u001ehA 4(ByK.Vӱ#%@&?7]sMx=O\u001ehA 4(ByK.V";
      n[52] = "\n&\u0003\u0001\r\u0014V7\t\u000foĿ7kB\u000eQ\u0011P7S\u0004_s";
      n[53] = "+_SW\u000b\u001awNYYiӑ\u0016\u001f\\SQGgV\u0001\u0014\u000f";
      n[54] = "=39vQ\u001b3<:s4N3-:*X|`o`}\u000b+:>((\u000e\u001ankep4";
      n[55] = "(Bt'P[-\u001fiHPQ=(p\"dQ=\u000fl.PGAHhy\u000eA\u007fN3)\u0003<";
      n[56] = ")|64[Tum<:9ѳ\u0014<90\u0001\teudw_";
      n[57] = "17J.l*m&@ \u000eȟ\fzK(g5r,FveM";
      n[58] = ".[\r\u0006P\b+\u0006\u0010iϤozZL\u0000G\u0011,W\u0012\u0002?";
      n[59] = "rRZ\u001e7w/J\u0005M\tx'\\AONhN\u0005\f\u001a`~0S\u0001Db\u0006rRZ\u001e7w/J\u0005M\t";
      n[60] = "E\u0015nK \u0017I[~Y@K,\\:P|\u001eA\r{W.g\u0017Z~\u00159\nF\u001byG@";
      n[61] = "\u001165\u0017(*F77\u0010R*\u0011!*N>\u0018Amr\u0014RrLe#Q,$A;!)";
      n[62] = "\"\u0013q\f90~\u0002{\u0002[ƺ\u001fS~\bcmn\u001a#O=";
      n[63] = "o\u0015Y\u0004\u000ePjHDk\u0006QMDI\r\u000eZ\u0006M\u001bR\u0019Q{\u001e\u0010\t\u001c7o\u0015Y\u0004\u000ePjHDk";
      n[64] = "\u0010TKnq\u001f\u0016\u000f\u001bc\f[FT\u001d!a!\u001bT\u001000GZ\b\u00102\f\u001c\u001b\t\u0013'rJ\u0016W\u0011_";
      n[65] = "\tv%\u0002\u0012bUg/\fpչ46*\u0006H?E\u007fwA\u0016";
      n[66] = "\bm\u0017W)?T|\u001dYKɱ5-\u0018SsbDdE\u0014-";
      n[67] = "+W\u0004\u000bY3\"\u0011T\u0017%?$Q4\u0015_1/BoR\u0018)uT\u0002\u0003Y.'-";
      n[68] = "G|Mf&N\u001bmGhDіz<Bb|\u0013\u000bu\u001f%\"";
      n[69] = "d'\u000b)\u0007886U8=.o*W)\\.rVXeAz46Z<Lx\t";
      n[70] = "i\u000f>Ml\u00075\u001e4C\u000eɃT\u0014e\u00146\\7\u001d`\u0001?`m\u0000t\u0015r\u001a3\u00167\f\u000e";
      n[71] = "l}|LdS;+\u007fL\u001d]b/ KJ\n<xx'q_yz Yv\t>?";
      n[72] = "M[\u001e\u001a\r5\u0011J\u0014\u0014o̭p@ECWn\u0013I@V^R";
      n[73] = "Uo2Z\u0007I\t~8TeΘhv8]\u001dH\u0015%3\u0006\u0018.Uo2Z\u0007I\t~8Te";
      n[74] = ".*A\u0005:$,sL\u0007\u0007%;BG[e)+f\\Xj\t&f\\@vD-qB\u0002}!zp@\u0005\u0007yp\"TDy/}|V<";
      n[75] = "\u00159\b$.j\u0017`\u0005&\u0013k\u0000I\u0013fok\u001fd1zy\n\u0016b\u000b#ioAc\t$\u00137K1\u001demaFo\u001f\u001d";
      n[76] = "B\u0019\u0015.\u0013h\u0015\u0018\u0017)i`V\u000f\u0003t\u0012\r\u001f\u0017\u0000\u007fUk^K\u0000}i0\u001fJ\u0003h\u0017f\u0012\u0014\u0001\u0010";
      n[77] = "Z\u001cdx\u0000=\\Q2`9a]Su\u0002\tbZL5dH>ZN\t";
      n[78] = "\u0004{gp-9\u0004xb%\u0014h\u0010Ok,qxk908(p\u0006hq?z\tV25(lw\u0000?k*\u0014";
      n[79] = "]:M~D}\u0001+Gp&q`uC)\u0016f\u0019,A\"_\u001a_u\u0015pZc\u0006w\u001e9&";
      n[80] = "jA\u001e\u00109Hh\u0018\u0013\u0012\u0004I\u007f)\u000bR\u007fIz\u001c'Nn(i\u001a\u001d\u0017~M>\u001b\u001f\u0010\u0004\u00154I\u000bQzC9\u0017\t)";
      n[81] = "\u001b7VGzX\u001d3\b]\u0015A\u0016)\r]ysAdP\u0002)$FeUSmZ\u0010h\u000bQ\u0015";
      n[82] = "0rM[{TlcGU\u0019ʎ\r?L]pKsiA\u0003r30rM[{TlcGU\u0019";
      n[83] = "r(J\u0012\u0016[.9@\u001ctՂOhE\u0016L\u0006>!\u0018Q\u0012";
      n[84] = "}\u001e{w\u0003'*\u001fypy'}\td.\u0015\u0015)K5pEB-E< \u0001<{Hb\"y";
      n[85] = "LT\u0001\u007fx8I\t\u001c\u0010v$e\u0004\u0014|z9%XH(~'[\u000eEv|_";
      n[86] = "\u0015SYK]\u001eHEL_&\u001b\u001aFAJJ)J\u0006\u001e\u0012&\u001c\rQCQE\u0015K\u0001_-";
      n[87] = "\u0017EH$\u0019\u0005\u0011\b\u001e< _\u0014\u0001c3PC}G\u0015fIG\u0003\u0011\u00188K?";
      n[88] = "tNoV\bp(_eXjɗI\u000e`RR-8G=\u0015\f";
      n[89] = "S~v\u000b{\u0011V#kd{\u001bF\u0006k\u0000O\u000bP\u0014b\u0018h\u0017\\ td/\u0013\u000b~rZ)H[s\u000f";
      n[90] = "\u000fh496\u0010Sy>7Tˮ2%5?=\u000fLs8a?w\u000fh496\u0010Sy>7T";
      n[91] = "n\u0011I\u001e9H2\u0000C\u0010[ёS\\H\u00182W-\nEF0/n\u0011I\u001e9H2\u0000C\u0010[";
      n[92] = "t\u001b\u0011C\"5(\n\u001bM@҂IV\u0010E)*7\u0000\u001d\u001b+Rt\u001b\u0011C\"5(\n\u001bM@";
      n[93] = "N'\r'e\u0010\u00126\u0007)\u0007Īsj\f!n\u000f\r<\u0001\u007flwN'\r'e\u0010\u00126\u0007)\u0007";
      n[94] = "@%\u0018+\u0019_Ex\u0005D\rUUJ\b \u000bU)$\u0004.\u0019\u0004OeX.\u001b8\u0010k\u001a\"\nBN}Y;v";
      n[95] = "nz\u000677;2k\f9UȚS:\t3mf\"sTt3";
      n[96] = "?^r\u0001=lcO,\u0010\u0007x?S\u0015\u0010c~.N(\u001bB~4F \u0010}\u0017=V%L>'=U \u0019\u0007";
      n[97] = "JA\u0000%\u0013]\u0016P\n+qϪw\u0001\u000f!I\u0000\u0006HRf\u0017";
      n[98] = "79?WW4k(5Y5г\ny0S\ri{0m\u0014S";
      n[99] = "\u001a\b\u001es`OBT\u001e=\f\u001a\u0012INj`(A\n\u00142\fBO\rGur\u0014BSE\r";
      n[100] = "kR\u0002iT$i\u000b\u000fki%~<\u00130\b/a\u000f36\u0015%y\u0013~=\u0002;;\u0018\u001bj\u00039<bC`Q-}\u001c\u0015m\u000f/\u0005";
      n[101] = ":_\u0015;,^fN\u001f5Nұ\u0007\u001f\u001a?v\u0003vVGx(";
      n[102] = "\u0017pUX\u0018\u001fKa_Vzμ*=T^\u0013\u0000TkY\u0000\u0011x\u00170\\\u000f\u0002\u0006A=\u0002\rzE\u001a8\r\u001e\u0004\u0013\u0017f\u000ffGH\u0012i\u001c\u0018\u0011ELkd[J@Cx\u001a\rG\u001eA\u0000Y\u0016KFHg\u0005\u0007AH*";
      n[103] = "6NyP\u000erj_s^l˼\u000b\u000evTT/zG+\u0013\n";
      n[104] = "z\r^\u0010  &\u001cT\u001eB\u0084G@_\u0016+?9\u0016RH)";
      n[105] = "c\u000b\tVSNc\b\f\u0003j\u001fw<\u0019\u0006\u0007\u0018`rXZ\u0013Bu\u001f\t\u001b\u0014\u0010\fOS_\u0003\u0006r\u0019^\u0001\u0001~";
      n[106] = "\u0013`\u007fN\rC\u0004 |\u001c1_\u001d\u001dn\u0018\tQ\u000f}9N\nQ";
      n[107] = "y\u0001\u0014IL\n%\u0010\u001eG.ΉDL\u0015OG\u0015:\u001a\u0018\u0011EmyA\u001d\u001eV\u0013/LC\u001c.P4@\u001b\u0015I\f%J\u0015w";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = n(875441187717674L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(875441187717674L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     n[var4] = var19;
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
               var23 = n(875441187717674L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 197 && var8 != 221 && var8 != 214) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 204) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Setting_68FECE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
