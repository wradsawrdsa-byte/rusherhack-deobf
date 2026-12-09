package org.rusherhack.core.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class CommandUtils {
   private static int Ы;
   private static final long a = C_D10D50.a(5193195643528083737L, 7998424257739867272L, MethodHandles.lookup().lookupClass()).a(94955891542563L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[55];
   private static final String[] i = new String[55];

   public static List<String> processArguments(String param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/CommandUtils.a J
      // 003: ldc2_w 64378158141751
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -1724061392265478101
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/command/AbstractCommand.Ƶ ()[Ljava/lang/String;
      // 014: aload 6
      // 016: ldc2_w -1720716008555866983
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 01f: astore 6
      // 021: new java/util/ArrayList
      // 024: dup
      // 025: invokespecial java/util/ArrayList.<init> ()V
      // 028: astore 9
      // 02a: astore 4
      // 02c: new java/lang/StringBuilder
      // 02f: dup
      // 030: invokespecial java/lang/StringBuilder.<init> ()V
      // 033: astore 0
      // 034: bipush 3
      // 035: bipush 4
      // 036: iand
      // 037: bipush 1
      // 038: dup
      // 039: pop2
      // 03a: istore 7
      // 03c: bipush 3
      // 03d: bipush 4
      // 03e: iand
      // 03f: bipush 1
      // 040: dup
      // 041: pop2
      // 042: dup
      // 043: istore 8
      // 045: aload 6
      // 047: ldc2_w -1720460611496861139
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual java/lang/String.length ()I
      // 050: if_icmpge 23b
      // 053: aload 6
      // 055: iload 8
      // 057: ldc2_w -1724437017158607098
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual java/lang/String.charAt (I)C
      // 060: dup
      // 061: istore 5
      // 063: aload 4
      // 065: ifnonnull 247
      // 068: aload 4
      // 06a: ifnonnull 116
      // 06d: goto 07d
      // 070: ldc2_w -1720774381763820193
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: sipush 8203
      // 080: ldc2_w 1414201606975251834
      // 083: lload 2
      // 084: lxor
      // 085: invokedynamic z (IJ)I bsm=org/rusherhack/core/command/CommandUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: if_icmpeq 114
      // 090: goto 0a0
      // 093: ldc2_w -1720774381763820193
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: iload 5
      // 0a2: aload 4
      // 0a4: ifnonnull 116
      // 0a7: goto 0b7
      // 0aa: ldc2_w -1720774381763820193
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: sipush 5052
      // 0ba: ldc2_w 3781375061480986318
      // 0bd: lload 2
      // 0be: lxor
      // 0bf: invokedynamic z (IJ)I bsm=org/rusherhack/core/command/CommandUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: bipush 1
      // 0c5: dup
      // 0c6: pop2
      // 0c7: if_icmpeq 114
      // 0ca: goto 0da
      // 0cd: ldc2_w -1720774381763820193
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: iload 5
      // 0dc: sipush 26526
      // 0df: ldc2_w 2959996709335016170
      // 0e2: lload 2
      // 0e3: lxor
      // 0e4: invokedynamic z (IJ)I bsm=org/rusherhack/core/command/CommandUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: bipush 1
      // 0ea: dup
      // 0eb: pop2
      // 0ec: aload 4
      // 0ee: ifnonnull 1bc
      // 0f1: goto 101
      // 0f4: ldc2_w -1720774381763820193
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast net/minecraft/class_151
      // 0fd: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 100: athrow
      // 101: if_icmpne 185
      // 104: goto 114
      // 107: ldc2_w -1720774381763820193
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: iload 7
      // 116: aload 4
      // 118: ifnonnull 145
      // 11b: ifne 144
      // 11e: goto 12e
      // 121: ldc2_w -1720774381763820193
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: bipush 2
      // 12f: bipush 3
      // 130: ixor
      // 131: dup
      // 132: dup
      // 133: pop2
      // 134: goto 148
      // 137: ldc2_w -1720774381763820193
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast net/minecraft/class_151
      // 140: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 143: athrow
      // 144: bipush 0
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: istore 7
      // 14a: iload 1
      // 14b: aload 4
      // 14d: ifnonnull 238
      // 150: ifne 233
      // 153: goto 163
      // 156: ldc2_w -1720774381763820193
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast net/minecraft/class_151
      // 15f: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 162: athrow
      // 163: aload 0
      // 164: iload 5
      // 166: ldc2_w -1722356763758461190
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 16f: pop
      // 170: aload 4
      // 172: ifnull 233
      // 175: goto 185
      // 178: ldc2_w -1720774381763820193
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: checkcast net/minecraft/class_151
      // 181: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 184: athrow
      // 185: iload 5
      // 187: aload 4
      // 189: ifnonnull 1c1
      // 18c: goto 19c
      // 18f: ldc2_w -1720774381763820193
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: checkcast net/minecraft/class_151
      // 198: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19b: athrow
      // 19c: sipush 20822
      // 19f: ldc2_w 6643063529472496677
      // 1a2: lload 2
      // 1a3: lxor
      // 1a4: invokedynamic z (IJ)I bsm=org/rusherhack/core/command/CommandUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: bipush 1
      // 1aa: dup
      // 1ab: pop2
      // 1ac: goto 1bc
      // 1af: ldc2_w -1720774381763820193
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: if_icmpne 216
      // 1bf: iload 7
      // 1c1: aload 4
      // 1c3: ifnonnull 210
      // 1c6: ifne 216
      // 1c9: goto 1d9
      // 1cc: ldc2_w -1720774381763820193
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast net/minecraft/class_151
      // 1d5: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d8: athrow
      // 1d9: aload 9
      // 1db: aload 0
      // 1dc: ldc2_w -1721034513895679175
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1e5: ldc2_w -1720812946115518886
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f0: aload 0
      // 1f1: bipush 3
      // 1f2: bipush 3
      // 1f3: ixor
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: ldc2_w -1722123183497314846
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual java/lang/StringBuilder.setLength (I)V
      // 200: goto 210
      // 203: ldc2_w -1720774381763820193
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: checkcast net/minecraft/class_151
      // 20c: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20f: athrow
      // 210: pop
      // 211: aload 4
      // 213: ifnull 233
      // 216: aload 0
      // 217: iload 5
      // 219: ldc2_w -1722356763758461190
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 222: pop
      // 223: goto 233
      // 226: ldc2_w -1720774381763820193
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: checkcast net/minecraft/class_151
      // 22f: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 232: athrow
      // 233: iinc 8 1
      // 236: iload 8
      // 238: goto 045
      // 23b: aload 0
      // 23c: ldc2_w -1721486479760439255
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: invokeinterface java/lang/CharSequence.isEmpty ()Z 1
      // 247: aload 4
      // 249: ifnonnull 286
      // 24c: ifne 287
      // 24f: goto 25f
      // 252: ldc2_w -1720774381763820193
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: checkcast net/minecraft/class_151
      // 25b: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25e: athrow
      // 25f: aload 9
      // 261: aload 0
      // 262: ldc2_w -1721034513895679175
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 26b: ldc2_w -1720812946115518886
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 276: goto 286
      // 279: ldc2_w -1720774381763820193
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: checkcast net/minecraft/class_151
      // 282: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 285: athrow
      // 286: pop
      // 287: aload 9
      // 289: ldc2_w -1721205024418249481
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 292: ifeq 2b2
      // 295: bipush 3
      // 296: anewarray 47
      // 299: ldc2_w -1724206610125669749
      // 29c: lload 2
      // 29d: invokedynamic Ô (Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: goto 2b2
      // 2a5: ldc2_w -1720774381763820193
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast net/minecraft/class_151
      // 2ae: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b1: athrow
      // 2b2: areturn
   }

   public static List<String> generateSyntaxList(CommandData var0, boolean var1, boolean var2) {
      long var3 = a ^ 24534816427939L;
      int var10003 = b<"z">(22096, 8698460976090009012L ^ var3);
      boolean var10005 = true;
      return c<"Ô">(var0, var1, var2, var10003, 3930291996425004283L, var3);
   }

   public static List<String> generateSyntaxList(CommandData var0, boolean var1, boolean var2, int var3) {
      long var4 = a ^ 16808331754531L;
      int var10004 = 5 >> 3;
      boolean var10006 = true;
      return c<"Ô">(var0, var1, var2, var3, var10004, 364006234960491914L, var4);
   }

   private static List<String> â(CommandData param0, boolean param1, boolean param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/CommandUtils.a J
      // 003: ldc2_w 98158045521650
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: astore 9
      // 00c: ldc2_w -2317237766538315794
      // 00f: lload 5
      // 011: invokedynamic Ô (JJ)[Ljava/lang/String; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: new java/util/ArrayList
      // 019: dup
      // 01a: invokespecial java/util/ArrayList.<init> ()V
      // 01d: astore 8
      // 01f: astore 7
      // 021: aload 9
      // 023: ldc2_w -2316379817457080076
      // 026: lload 5
      // 028: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ldc2_w -2317569832054381858
      // 030: lload 5
      // 032: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: dup
      // 038: astore 0
      // 039: ldc2_w -2317411114239504074
      // 03c: lload 5
      // 03e: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifeq 13f
      // 046: aload 0
      // 047: ldc2_w -2317119351059436523
      // 04a: lload 5
      // 04c: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: checkcast org/rusherhack/core/command/CommandData$MethodData
      // 054: astore 10
      // 056: new java/lang/StringBuilder
      // 059: dup
      // 05a: invokespecial java/lang/StringBuilder.<init> ()V
      // 05d: astore 11
      // 05f: aload 7
      // 061: ifnonnull 122
      // 064: iload 2
      // 065: aload 7
      // 067: ifnonnull 140
      // 06a: goto 078
      // 06d: ldc2_w -2315985891871411558
      // 070: lload 5
      // 072: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: ifeq 105
      // 07b: goto 089
      // 07e: ldc2_w -2315985891871411558
      // 081: lload 5
      // 083: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 9
      // 08b: dup
      // 08c: astore 12
      // 08e: ldc2_w -2316129388801294166
      // 091: lload 5
      // 093: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ifnull 0ec
      // 09b: aload 11
      // 09d: bipush 5
      // 09e: bipush 3
      // 09f: ishr
      // 0a0: bipush 1
      // 0a1: dup
      // 0a2: pop2
      // 0a3: aload 12
      // 0a5: ldc2_w -2316129388801294166
      // 0a8: lload 5
      // 0aa: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc2_w -2316759392451283450
      // 0b2: lload 5
      // 0b4: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 " ]
      // 0be: ldc2_w -2317068884177155828
      // 0c1: lload 5
      // 0c3: invokedynamic Ë (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 12
      // 0ca: ldc2_w -2316129388801294166
      // 0cd: lload 5
      // 0cf: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: astore 12
      // 0d6: pop
      // 0d7: aload 12
      // 0d9: aload 7
      // 0db: ifnonnull 16c
      // 0de: goto 08e
      // 0e1: ldc2_w -2315985891871411558
      // 0e4: lload 5
      // 0e6: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 11
      // 0ee: aload 9
      // 0f0: ldc2_w -2316759392451283450
      // 0f3: lload 5
      // 0f5: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w -2316489906319763604
      // 0fd: lload 5
      // 0ff: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: pop
      // 105: aload 10
      // 107: ldc2_w -2316640707879914760
      // 10a: lload 5
      // 10c: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 11
      // 113: invokedynamic accept (Ljava/lang/StringBuilder;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/core/command/CommandUtils.lambda$generateSyntaxList$0 (Ljava/lang/StringBuilder;Lorg/rusherhack/core/command/CommandData$ArgumentData;)V, (Lorg/rusherhack/core/command/CommandData$ArgumentData;)V ]
      // 118: ldc2_w -2316566964622629868
      // 11b: lload 5
      // 11d: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 0
      // 123: aload 8
      // 125: aload 11
      // 127: ldc2_w -2316877770600239876
      // 12a: lload 5
      // 12c: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w -2316237289032504929
      // 134: lload 5
      // 136: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: pop
      // 13c: goto 039
      // 13f: iload 1
      // 140: aload 7
      // 142: ifnonnull 158
      // 145: ifeq 1d0
      // 148: goto 156
      // 14b: ldc2_w -2315985891871411558
      // 14e: lload 5
      // 150: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: iload 4
      // 158: iload 3
      // 159: if_icmpge 1d0
      // 15c: aload 9
      // 15e: goto 16c
      // 161: ldc2_w -2315985891871411558
      // 164: lload 5
      // 166: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: ldc2_w -2317620146835524545
      // 16f: lload 5
      // 171: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w -2317569832054381858
      // 179: lload 5
      // 17b: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: dup
      // 181: astore 0
      // 182: ldc2_w -2317411114239504074
      // 185: lload 5
      // 187: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ifeq 1d0
      // 18f: aload 0
      // 190: ldc2_w -2317119351059436523
      // 193: lload 5
      // 195: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: checkcast org/rusherhack/core/command/CommandData
      // 19d: astore 10
      // 19f: aload 0
      // 1a0: aload 8
      // 1a2: aload 10
      // 1a4: bipush 1
      // 1a5: dup
      // 1a6: pop2
      // 1a7: bipush 5
      // 1a8: bipush 2
      // 1a9: ishr
      // 1aa: dup
      // 1ab: dup_x1
      // 1ac: dup
      // 1ad: pop2
      // 1ae: iload 3
      // 1af: iload 4
      // 1b1: bipush 4
      // 1b2: bipush 5
      // 1b3: ixor
      // 1b4: dup
      // 1b5: dup
      // 1b6: pop2
      // 1b7: iadd
      // 1b8: ldc2_w -2315866489148461221
      // 1bb: lload 5
      // 1bd: invokedynamic Ô (Ljava/lang/Object;ZZIIJJ)Ljava/util/List; bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w -2317475303425719556
      // 1c5: lload 5
      // 1c7: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/command/CommandUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: pop
      // 1cd: goto 182
      // 1d0: aload 8
      // 1d2: areturn
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/CommandUtils.a J
      // 03: ldc2_w 68376157488491
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 4
      // 11: bipush 4
      // 12: bipush 5
      // 13: ixor
      // 14: ishl
      // 15: ixor
      // 16: bipush 4
      // 17: bipush 3
      // 18: ishl
      // 19: bipush 5
      // 1a: bipush 2
      // 1b: ishr
      // 1c: ixor
      // 1d: bipush 4
      // 1e: dup
      // 1f: ishl
      // 20: bipush 3
      // 21: bipush 2
      // 22: ishl
      // 23: bipush 2
      // 24: bipush 3
      // 25: ixor
      // 26: ixor
      // 27: ixor
      // 28: aload 5
      // 2a: checkcast java/lang/String
      // 2d: dup
      // 2e: astore 5
      // 30: ldc2_w -4880856853023099279
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: invokevirtual java/lang/String.length ()I
      // 39: dup
      // 3a: newarray 5
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: swap
      // 40: bipush 5
      // 41: bipush 2
      // 42: ishr
      // 43: isub
      // 44: dup_x2
      // 45: istore 0
      // 46: astore 3
      // 47: istore 6
      // 49: dup_x2
      // 4a: pop
      // 4b: istore 4
      // 4d: pop
      // 4e: iflt a2
      // 51: aload 3
      // 52: aload 5
      // 54: iload 0
      // 55: dup_x1
      // 56: ldc2_w -4878078897518720166
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual java/lang/String.charAt (I)C
      // 5f: iinc 0 -1
      // 62: iload 4
      // 64: ixor
      // 65: i2c
      // 66: castore
      // 67: iload 0
      // 68: iflt a2
      // 6b: goto 7b
      // 6e: ldc2_w -4881180251615702781
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: aload 3
      // 7c: aload 5
      // 7e: iload 0
      // 7f: iinc 0 -1
      // 82: dup_x1
      // 83: ldc2_w -4878078897518720166
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual java/lang/String.charAt (I)C
      // 8c: iload 6
      // 8e: ixor
      // 8f: i2c
      // 90: castore
      // 91: iload 0
      // 92: goto 4e
      // 95: ldc2_w -4881180251615702781
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/core/command/CommandUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: new java/lang/String
      // a5: dup
      // a6: aload 3
      // a7: invokespecial java/lang/String.<init> ([C)V
      // aa: areturn
   }

   public static void h(int var0) {
      Ы = var0;
   }

   public static int ƣ() {
      return Ы;
   }

   public static int ҫ() {
      int var0 = ƣ();

      try {
         return var0 == 0 ? 74 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var20 = a ^ 131062727146640L;
      a();
      long var10001 = -4197554297036892724L;
      h(0);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "Ðñî\te¶Ë(.à\u008fU\u0003#\u001dê\u0010!\u0092,Àå>|ÕIáÆ\u00882Í<;";
      int var17 = "Ðñî\te¶Ë(.à\u008fU\u0003#\u001dê\u0010!\u0092,Àå>|ÕIáÆ\u00882Í<;".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var31 = a(var19).intern();
         byte var26 = -1;
         var18[var16++] = var31;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "Ý\u0000vë³\u0092Ç£P\u008b\u0018Q\u001d9\"\u007fá'[ïø\u0095j¦";
            int var5 = "Ý\u0000vë³\u0092Ç£P\u008b\u0018Q\u001d9\"\u007fá'[ïø\u0095j¦".length();
            byte var2 = 0;

            label32:
            while (true) {
               byte var28 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var28, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               int var29 = var3++;
               long var34 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte var37 = -1;

               while (true) {
                  long var8 = var34;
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
                  long var39 = ((long)var10[0] & 255L) << 56
                     | ((long)var10[1] & 255L) << 48
                     | ((long)var10[2] & 255L) << 40
                     | ((long)var10[3] & 255L) << 32
                     | ((long)var10[4] & 255L) << 24
                     | ((long)var10[5] & 255L) << 16
                     | ((long)var10[6] & 255L) << 8
                     | (long)var10[7] & 255L;
                  switch (var37) {
                     case 0:
                        var25[var29] = var39;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[5];
                           return;
                        }
                        break;
                     default:
                        var25[var29] = var39;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "\u0096Çf\u00919U_ûVâ#\u0080-\u0093\u0012\u0098";
                        var5 = "\u0096Çf\u00919U_ûVâ#\u0080-\u0093\u0012\u0098".length();
                        var2 = 0;
                  }

                  byte var30 = var2;
                  var2 += 8;
                  var7 = var4.substring(var30, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var29 = var3++;
                  var34 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  var37 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28893;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/command/CommandUtils", var10);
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
         throw new RuntimeException("org/rusherhack/core/command/CommandUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11620;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/core/command/CommandUtils", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/core/command/CommandUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 34;
               case 2 -> 57;
               case 3 -> 18;
               case 4 -> 59;
               case 5 -> 37;
               case 6 -> 55;
               case 7 -> 58;
               case 8 -> 24;
               case 9 -> 36;
               case 10 -> 25;
               case 11 -> 63;
               case 12 -> 39;
               case 13 -> 17;
               case 14 -> 19;
               case 15 -> 21;
               case 16 -> 0;
               case 17 -> 28;
               case 18 -> 53;
               case 19 -> 41;
               case 20 -> 8;
               case 21 -> 14;
               case 22 -> 13;
               case 23 -> 60;
               case 24 -> 51;
               case 25 -> 52;
               case 26 -> 61;
               case 27 -> 5;
               case 28 -> 7;
               case 29 -> 27;
               case 30 -> 22;
               case 31 -> 49;
               case 32 -> 42;
               case 33 -> 62;
               case 34 -> 43;
               case 35 -> 50;
               case 36 -> 45;
               case 37 -> 46;
               case 38 -> 4;
               case 39 -> 38;
               case 40 -> 33;
               case 41 -> 1;
               case 42 -> 3;
               case 43 -> 30;
               case 44 -> 54;
               case 45 -> 15;
               case 46 -> 48;
               case 47 -> 29;
               case 48 -> 11;
               case 49 -> 40;
               case 50 -> 9;
               case 51 -> 20;
               case 52 -> 16;
               case 53 -> 2;
               case 54 -> 10;
               case 55 -> 12;
               case 56 -> 23;
               case 57 -> 56;
               case 58 -> 44;
               case 59 -> 47;
               case 60 -> 32;
               case 61 -> 35;
               case 62 -> 31;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      h[0] = "zu3*t'fo1vn3vlzgi p)'ar&|i3*U7as=ja";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = ":XwL\u001a\u00071Wf\u0003g\u001f\"PoJ";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = char.class;
      i[4] = "java/lang/Character";
      h[5] = "\r\u0013\u0015!\u0007\f\u0006\u001c\u0004nz\u0014\u0015\u001b\r'k\u0015\u000e\u001e\u0007%[";
      h[6] = "pP\n\u0010ZZlJ\bL@N|IC]G]z\f\u000eQEB~L\t\u0010iMlV\u001f_K[\\M\u0000SIA{";
      h[7] = "\u0015l LzI`L+Ck\u0006\u001dT8DbOu";
      h[8] = void.class;
      i[8] = "java/lang/Void";
      h[9] = "&\t{%K`8\u0001aj)|?\u001c";
      h[10] = "gA$E\u0004glN5\neigE1P";
      h[11] = "wHs\u0004wN\u0002hx\u000bf\u0001\u007fpk\foH\u0017";
      h[12] = "DLo\u0003\u0017eXVm_\rqHU&N\nbN\u0010kB\b}JPl\u0003&\u007fFSiC\u0001E_Wd^";
      h[13] = "\"jF\u0012.O\"jQN\"@8!QP\"U?P\u0003\tr";
      h[14] = "\u0005\tV(pp\u0019\u0013Ttjd\t\u0010\u001femw\u000fURioh\u000b\u0015U(Aj\u0007\u0016PhfA\u000b\u000fP";
      h[15] = "XRA\u0011g'FZ[^\u0000&WAV\u0004& ";
      h[16] = "\r\u0007T\u0016^;\u0013\u000fNY3!\u000b\nG\u0014\u0004'\b\b";
      h[17] = "2A\u0015P\by.[\u0017\f\u0012m>X\\\u001d\u0015~8\u001d\u0011\u0011\u0017a<]\u0016P9c0^\u0013\u0010\u001eH<G\u0013Z7i)[\u001d\u001a>m)R";
      h[18] = "*65M!14>/\u0002i1.47E`*n\u0014,B|1-21";
      h[19] = ")\u0001Ps\\\u00135\u001bR/F\u0007%\u0018\u0019>A\u0014#]T2C\u000b'\u001dSsm\t+\u001eV3J\"'\u0007Vyo\u0014!\u0006Z8@\u0012\u0002\u0012C<";
      h[20] = "0>Ao:!,$C3 5<'\b\"$=:\"Ro)$6b@$) *>Co+;2!G/,z>>Ao\u0001 :!t$.1-)H\"-";
      h[21] = "[\u000e\u0000\u0007}WG\u0014\u0002[gCW\u0017IJcKQ\u0012\u0013\u0007fOD\u0010Iŕ";
      h[22] = ")~\u000f;\t-\\^\u00044\u0018b=P\u000f?\u001c8I";
      h[23] = "{V~;9\u0002yS`j_\u0018\"^e\u001d#sxW~k\"\u0014y].>_I?Tf,b\t)EbT";
      h[24] = "L^\u0006&\u001eQ\n\u0002Yxbɀp\u000eS!\u0004\u0012\fNS\"\u0010lN\u000e\u0002d\u001b\u0014LRScb";
      h[25] = "5<uGS849*\u001bk:!'u\u0010\r4=[eF\u0015f5!w\u0005R]";
      h[26] = ";\u0010s7V$}L,i*Ƥ\u0007@&0Lg{\u0000&3X\u0019";
      h[27] = "r.X\u0003hD!.X\u0015XCv#[hg\u0018j<B\u0015!Wzj'";
      h[28] = "CR\r\u001b!#O\u0004\u0010AL<GE1\u0002&\u0018M\\\u000f\u0016*?Q9T\u0004s!L\u0004\u0003F&k*";
      h[29] = "W\bKw0F\u0000J\u001e=V\u001a\u0015\u001e\u000el*\u001c\u0013s\u001dx)\u0010Y\u0012Nx)\u0006i";
      h[30] = "3\u0014\u000f\u0005s%dVZO\u0015qa\u0003y\u0013q\u0018gQT\u0007(ijSM\u0019\u0015i<\u0011\u000b\u001bo{\u007fV0";
      h[31] = "2c*<B-ac**r,2e\u0013:\u00020[od)I !}'nr";
      h[32] = "[#5KJKWu(\u0011'T_4\u0014FBV2q3NH]Cs6P\u0019;";
      h[33] = "t-y_\u007f{uu=\f\u0007e3Y$K{uHepM<h2w3\n\u0007";
      h[34] = "D\u001ebO\u0017FC\u000ei\u0013,\u0012T\u000fr\u0012A\u001dR\u001b\u000fIWD\\\u00062\u001e\u0015\u0011\u0016`";
      h[35] = "mk'I:\u0017:)r\u0003\\D4jUR7JS{\u007fY'\u0013#*\"Xe*m rG%Ro|#@\\";
      h[36] = "ct\u001b[k<b,_\b\u0013\"96NMoCe-B\bn$d'\u0012]\u0013z>,LQbx;2\u001d7/zg![H.\"#r#";
      h[37] = "Xc\n\u0007XTH;\tgԡ:Fo\u0015\\L@T,Rg";
      h[38] = "Q\u001e\u0003\u0016\u0004&P\u001b\\J<%T\u001c\u000f&\u0005\"\\\u0016\u0004W\u0007'BGb";
      h[39] = "}\nY\u007f,T|R\u001d,TW&h\u001di5M.3Xr5D'BZw+\u0015A";
      h[40] = "k\by\u007f\b}<J,5n)9\u001fF2S1:\u0016;t\u001c!ls7<\u0010{9\t%\u007fW@";
      h[41] = "j\u0015g+o?fCzq\u0002 n\u0002X&x\"e\u0002\u0000&i(g\u0013p*?5=~";
      h[42] = "\bX7@'$\n])\u0011A)KX3/x4PV0^z1N\u0007V";
      h[43] = ".M\u0002\u0017[p'\f\b\u0017*r\u001e\u0003\u0002\u0002\u001b #@\u0001\u0002S\u001b/X\u0001Z\u0011&l[\u0001\u0012*";
      h[44] = "\u0012LD\u0001\f_\u0013\u0014\u0000RtIV\r\u0011\u000b\u0018 \u0017\u0014\u001d\u0002\u0012Q\u0015\u0011\u0003St\u001c\u0017M\u0010\u0015\u000b\u001dO\tCm";
      h[45] = "\u000bI&\u007ff\u0015\u0002\b,\u007f\u0017\u0011VP!y~\u0002Vm=ek\u0017Kr-xk~R]+gz\u000e^\u000b6=\u0017\u000f\nHwom\u001dI\u000fLr&\u0000\u0000Z6`eG;\f,b(\u0003\\\r&2}~\u0005MsqqCR\u000f&;\u0017";
      h[46] = "l\u0004$5!\u0003`R9oL\u001ch\u0013\u0006<0\u0013b\u00038Qr\b:\u001d%l%JoWC";
      h[47] = "60\u0002EgW45\u001c\u0014\u0001Bb7\fVa&51\u0002\u0015|A4;R@\u0001";
      h[48] = "/%\u0006])\n\u007f5\u001b\u0005\u0015\u0019Bv\u0017YzS3t\u0012G+5{.\u0017WsDy+\t\u0006\u0015";
      h[49] = "-m8\u001e|\u0007$,2\u001e\r\f\u001d(2\u00032\u0011z)8Sgl#\"8\u001et\u0014!~i\u0019\r";
      h[50] = "\u0016u8\f\u001fG\u0017-|_gQR4m\u0006\u000b8\u00101c\u0019\u001f\u0005P'r\u001dg\u0004\u0013tl\u0018\u0018\u0005K0?`";
      h[51] = "Vf!F\u001a/\u000b8\u007fN*ż;</BE3J>*\\\u0014U\u0002d/LL$\u0000a1\u001d*";
      h[52] = "f7pu\u0003\\d2n$eC8,ts\u0019-f7pu\u0003\\d2n$eC0'z'Z\u0010.jx\u001a\\L>9wk^I h\u0011";
      h[53] = "l\u0006\bd#`eG\u0002dRá\\\u0010\t\u007f6f,\u001c_bl\u000b-H\u001c#>q?\u000b[\u0018#:\"B\u000eb1yeyXx34!\u001eYrca\\C\u0002ymv;B\b)8\u000bb\u0002]j465@\b R";
      h[54] = "RiZ\u001a\u000b1S1\u001eIs5\u0003,&\u001b\u0015!\u00120bL\u0013/Q-\u0005M\u0019\u007f\u0004P\\F\u00192\u0017(^\u001aH5n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = b(727725838216249L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(727725838216249L, 0L);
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
                     h[var4] = var19;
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
               var23 = b(727725838216249L, 0L);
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
         if (var8 != 'b' && var8 != 'O' && var8 != 'F' && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/command/CommandUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
