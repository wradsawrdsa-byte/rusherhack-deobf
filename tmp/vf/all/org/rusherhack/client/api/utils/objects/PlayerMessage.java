package org.rusherhack.client.api.utils.objects;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class PlayerMessage {
   private final String Є;
   private final String қ;
   private static boolean І;
   private static final long a = C_D10D50.a(-3530293496479644782L, 3090689460467392659L, MethodHandles.lookup().lookupClass()).a(254810179841494L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[56];
   private static final String[] g = new String[56];

   public PlayerMessage(String var1, String var2) {
      this.қ = var1;
      this.Є = var2;
   }

   public String getSender() {
      long var1 = a ^ 51477559910526L;
      long var10001 = 8581933907594240749L;
      return this.қ;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/PlayerMessage.a J
      // 03: ldc2_w 55305121374627
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 4
      // 0c: dup
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 5
      // 10: iand
      // 11: ixor
      // 12: bipush 2
      // 13: bipush 5
      // 14: ixor
      // 15: bipush 3
      // 16: bipush 5
      // 17: ixor
      // 18: bipush 4
      // 19: ishl
      // 1a: bipush 4
      // 1b: bipush 2
      // 1c: bipush 3
      // 1d: ixor
      // 1e: ishl
      // 1f: ixor
      // 20: aload 5
      // 22: checkcast java/lang/String
      // 25: dup
      // 26: astore 5
      // 28: ldc2_w 8559571051931460402
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/String.length ()I
      // 31: dup
      // 32: newarray 5
      // 34: bipush 1
      // 35: dup
      // 36: pop2
      // 37: swap
      // 38: bipush 3
      // 39: bipush 5
      // 3a: iand
      // 3b: isub
      // 3c: dup_x2
      // 3d: istore 0
      // 3e: astore 3
      // 3f: istore 6
      // 41: dup_x2
      // 42: pop2
      // 43: istore 4
      // 45: iflt 99
      // 48: aload 3
      // 49: aload 5
      // 4b: iload 0
      // 4c: dup_x1
      // 4d: ldc2_w 8558182071468710421
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual java/lang/String.charAt (I)C
      // 56: iinc 0 -1
      // 59: iload 4
      // 5b: ixor
      // 5c: i2c
      // 5d: castore
      // 5e: iload 0
      // 5f: iflt 99
      // 62: goto 72
      // 65: ldc2_w 8561105904486371284
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: aload 3
      // 73: aload 5
      // 75: iload 0
      // 76: iinc 0 -1
      // 79: dup_x1
      // 7a: ldc2_w 8558182071468710421
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: invokevirtual java/lang/String.charAt (I)C
      // 83: iload 6
      // 85: ixor
      // 86: i2c
      // 87: castore
      // 88: iload 0
      // 89: goto 45
      // 8c: ldc2_w 8561105904486371284
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: checkcast net/minecraft/class_151
      // 95: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 98: athrow
      // 99: new java/lang/String
      // 9c: dup
      // 9d: aload 3
      // 9e: invokespecial java/lang/String.<init> ([C)V
      // a1: areturn
   }

   public static PlayerMessage parse(String param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/objects/PlayerMessage.a J
      // 003: ldc2_w 29408897061702
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8921929221589724567
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 4
      // 01a: ifnonnull 04a
      // 01d: ifnonnull 048
      // 020: goto 030
      // 023: ldc2_w -8923319136933036751
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: new org/rusherhack/client/api/utils/objects/PlayerMessage
      // 033: dup
      // 034: aconst_null
      // 035: ldc ""
      // 037: invokespecial org/rusherhack/client/api/utils/objects/PlayerMessage.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 03a: areturn
      // 03b: ldc2_w -8923319136933036751
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: aload 5
      // 04a: ldc "'"
      // 04c: ldc2_w -8923157471597557184
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/String
      // 055: ldc2_w -8925760504042493738
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/String
      // 05e: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 061: astore 10
      // 063: aconst_null
      // 064: astore 6
      // 066: bipush 3
      // 067: bipush 3
      // 068: ixor
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: istore 7
      // 06e: bipush 3
      // 06f: bipush 2
      // 070: ishr
      // 071: bipush 1
      // 072: dup
      // 073: pop2
      // 074: istore 8
      // 076: bipush 3
      // 077: bipush 3
      // 078: ixor
      // 079: bipush 1
      // 07a: dup
      // 07b: pop2
      // 07c: dup
      // 07d: istore 9
      // 07f: aload 10
      // 081: arraylength
      // 082: bipush 5
      // 083: bipush 1
      // 084: dup
      // 085: pop2
      // 086: ldc2_w -8922094948607347192
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokestatic java/lang/Math.min (II)I
      // 08f: if_icmpge 429
      // 092: aload 10
      // 094: iload 9
      // 096: aaload
      // 097: astore 0
      // 098: aload 5
      // 09a: dup
      // 09b: aload 0
      // 09c: ldc2_w -8922832533606916715
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/String
      // 0a5: invokevirtual java/lang/String.indexOf (Ljava/lang/String;)I
      // 0a8: aload 0
      // 0a9: ldc2_w -8922584728476413481
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual java/lang/String.length ()I
      // 0b2: iadd
      // 0b3: ldc2_w -8921988634206803988
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 0bc: ldc2_w -8922374662219351471
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0c5: astore 11
      // 0c7: aload 6
      // 0c9: aload 4
      // 0cb: ifnonnull 459
      // 0ce: aload 4
      // 0d0: ifnonnull 0f7
      // 0d3: goto 0e3
      // 0d6: ldc2_w -8923319136933036751
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: ifnonnull 24c
      // 0e6: goto 0f6
      // 0e9: ldc2_w -8923319136933036751
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: ldc "\u001d"
      // 0f9: ldc2_w -8922323329852419152
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/lang/String
      // 102: ldc2_w -8922900556098159978
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast java/lang/String
      // 10b: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 10e: aload 4
      // 110: ifnonnull 193
      // 113: ifeq 192
      // 116: goto 126
      // 119: ldc2_w -8923319136933036751
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: aload 0
      // 127: ldc "9"
      // 129: ldc2_w -8923157471597557184
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/String
      // 132: ldc2_w -8925970148087871181
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: checkcast java/lang/String
      // 13b: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 13e: aload 4
      // 140: ifnonnull 193
      // 143: goto 153
      // 146: ldc2_w -8923319136933036751
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast net/minecraft/class_151
      // 14f: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 152: athrow
      // 153: ifeq 192
      // 156: goto 166
      // 159: ldc2_w -8923319136933036751
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: bipush 2
      // 167: bipush 3
      // 168: ixor
      // 169: dup
      // 16a: dup
      // 16b: pop2
      // 16c: aload 0
      // 16d: dup_x1
      // 16e: ldc2_w -8922584728476413481
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual java/lang/String.length ()I
      // 177: bipush 3
      // 178: bipush 5
      // 179: iand
      // 17a: dup
      // 17b: dup
      // 17c: pop2
      // 17d: isub
      // 17e: ldc2_w -8921827010510710997
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 187: astore 6
      // 189: aload 11
      // 18b: astore 5
      // 18d: iload 8
      // 18f: goto 42b
      // 192: iload 1
      // 193: ifne 24c
      // 196: ldc2_w -8922777615137922851
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19f: ldc2_w -8926113566882871226
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1a8: ifnull 24c
      // 1ab: goto 1bb
      // 1ae: ldc2_w -8923319136933036751
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast net/minecraft/class_151
      // 1b7: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ba: athrow
      // 1bb: aload 0
      // 1bc: ldc "\u001b"
      // 1be: ldc2_w -8922323329852419152
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast java/lang/String
      // 1c7: ldc ""
      // 1c9: ldc2_w -8921737621559000443
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: checkcast java/lang/CharSequence
      // 1d2: checkcast java/lang/CharSequence
      // 1d5: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1d8: astore 12
      // 1da: ldc2_w -8923096628058199946
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 1e3: ldc2_w -8922703346899975165
      // 1e6: lload 2
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: invokeinterface org/rusherhack/client/api/system/IServerState.getOnlinePlayers ()Ljava/util/Collection; 1
      // 1ee: ldc2_w -8921647747218809050
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 1f9: astore 13
      // 1fb: aload 13
      // 1fd: ldc2_w -8922151512979461634
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 208: ifeq 24c
      // 20b: aload 13
      // 20d: ldc2_w -8925868646376927692
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 218: checkcast net/minecraft/class_640
      // 21b: ldc2_w -8923249120472326907
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 224: ldc2_w -8921862862567708841
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 22d: aload 12
      // 22f: ldc2_w -8926044016154508408
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: checkcast java/lang/String
      // 238: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 23b: ifeq 1fb
      // 23e: aload 12
      // 240: astore 6
      // 242: aload 5
      // 244: aload 4
      // 246: ifnonnull 22d
      // 249: goto 24e
      // 24c: aload 5
      // 24e: ldc "="
      // 250: ldc2_w -8923157471597557184
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: checkcast java/lang/String
      // 259: ldc2_w -8922483703091808596
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: checkcast java/lang/CharSequence
      // 262: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 265: aload 4
      // 267: ifnonnull 27f
      // 26a: ifeq 3e8
      // 26d: goto 27d
      // 270: ldc2_w -8923319136933036751
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: checkcast net/minecraft/class_151
      // 279: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27c: athrow
      // 27d: iload 9
      // 27f: aload 4
      // 281: ifnonnull 32a
      // 284: ifle 2ff
      // 287: goto 297
      // 28a: ldc2_w -8923319136933036751
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: aload 0
      // 298: sipush 10870
      // 29b: ldc2_w 4889710747149295054
      // 29e: lload 2
      // 29f: lxor
      // 2a0: pop2
      // 2a1: pop
      // 2a2: ldc "whispers:"
      // 2a4: ldc2_w -8922323329852419152
      // 2a7: lload 2
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast java/lang/String
      // 2ad: ldc2_w -8926044016154508408
      // 2b0: lload 2
      // 2b1: pop2
      // 2b2: pop2
      // 2b3: checkcast java/lang/String
      // 2b6: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 2b9: aload 4
      // 2bb: ifnonnull 32a
      // 2be: goto 2ce
      // 2c1: ldc2_w -8923319136933036751
      // 2c4: lload 2
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: checkcast net/minecraft/class_151
      // 2ca: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cd: athrow
      // 2ce: ifeq 2ff
      // 2d1: goto 2e1
      // 2d4: ldc2_w -8923319136933036751
      // 2d7: lload 2
      // 2d8: pop2
      // 2d9: pop2
      // 2da: checkcast net/minecraft/class_151
      // 2dd: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e0: athrow
      // 2e1: aload 10
      // 2e3: iload 9
      // 2e5: bipush 3
      // 2e6: bipush 1
      // 2e7: ishr
      // 2e8: dup
      // 2e9: dup
      // 2ea: pop2
      // 2eb: isub
      // 2ec: aaload
      // 2ed: astore 12
      // 2ef: bipush 2
      // 2f0: bipush 3
      // 2f1: ixor
      // 2f2: dup
      // 2f3: dup
      // 2f4: pop2
      // 2f5: istore 7
      // 2f7: aload 12
      // 2f9: astore 6
      // 2fb: aload 0
      // 2fc: goto 3e9
      // 2ff: aload 0
      // 300: ldc2_w -8922261613314860468
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 309: sipush 6744
      // 30c: ldc2_w 3554958280253074913
      // 30f: lload 2
      // 310: lxor
      // 311: pop2
      // 312: pop
      // 313: ldc "plnwwau"
      // 315: ldc2_w -8923157471597557184
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: checkcast java/lang/String
      // 31e: ldc2_w -8922483703091808596
      // 321: lload 2
      // 322: pop2
      // 323: pop2
      // 324: checkcast java/lang/CharSequence
      // 327: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 32a: aload 4
      // 32c: ifnonnull 3d8
      // 32f: ifeq 3a1
      // 332: goto 342
      // 335: ldc2_w -8923319136933036751
      // 338: lload 2
      // 339: pop2
      // 33a: pop2
      // 33b: checkcast net/minecraft/class_151
      // 33e: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 341: athrow
      // 342: aload 0
      // 343: ldc "\u001b"
      // 345: ldc2_w -8922323329852419152
      // 348: lload 2
      // 349: pop2
      // 34a: pop2
      // 34b: checkcast java/lang/String
      // 34e: ldc ""
      // 350: ldc2_w -8921737621559000443
      // 353: lload 2
      // 354: pop2
      // 355: pop2
      // 356: checkcast java/lang/CharSequence
      // 359: checkcast java/lang/CharSequence
      // 35c: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 35f: aload 6
      // 361: ldc2_w -8926044016154508408
      // 364: lload 2
      // 365: pop2
      // 366: pop2
      // 367: checkcast java/lang/String
      // 36a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 36d: aload 4
      // 36f: ifnonnull 3d8
      // 372: goto 382
      // 375: ldc2_w -8923319136933036751
      // 378: lload 2
      // 379: pop2
      // 37a: pop2
      // 37b: checkcast net/minecraft/class_151
      // 37e: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 381: athrow
      // 382: ifne 3a1
      // 385: goto 395
      // 388: ldc2_w -8923319136933036751
      // 38b: lload 2
      // 38c: pop2
      // 38d: pop2
      // 38e: checkcast net/minecraft/class_151
      // 391: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 394: athrow
      // 395: bipush 5
      // 396: bipush 2
      // 397: ishr
      // 398: dup
      // 399: dup
      // 39a: pop2
      // 39b: istore 7
      // 39d: aload 0
      // 39e: goto 3e9
      // 3a1: aload 0
      // 3a2: aload 4
      // 3a4: ifnonnull 3dd
      // 3a7: sipush 21461
      // 3aa: ldc2_w 2658966914040439918
      // 3ad: lload 2
      // 3ae: lxor
      // 3af: pop2
      // 3b0: pop
      // 3b1: ldc "ph"
      // 3b3: ldc2_w -8923157471597557184
      // 3b6: lload 2
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: checkcast java/lang/String
      // 3bc: ldc2_w -8926044016154508408
      // 3bf: lload 2
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: checkcast java/lang/String
      // 3c5: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 3c8: goto 3d8
      // 3cb: ldc2_w -8923319136933036751
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: checkcast net/minecraft/class_151
      // 3d4: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d7: athrow
      // 3d8: ifeq 3e8
      // 3db: aload 6
      // 3dd: ifnonnull 3e8
      // 3e0: bipush 3
      // 3e1: bipush 5
      // 3e2: iand
      // 3e3: dup
      // 3e4: dup
      // 3e5: pop2
      // 3e6: istore 8
      // 3e8: aload 0
      // 3e9: ldc "\u001b"
      // 3eb: ldc2_w -8922323329852419152
      // 3ee: lload 2
      // 3ef: pop2
      // 3f0: pop2
      // 3f1: checkcast java/lang/String
      // 3f4: ldc2_w -8925970148087871181
      // 3f7: lload 2
      // 3f8: pop2
      // 3f9: pop2
      // 3fa: checkcast java/lang/String
      // 3fd: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 400: aload 4
      // 402: ifnonnull 426
      // 405: ifeq 421
      // 408: goto 418
      // 40b: ldc2_w -8923319136933036751
      // 40e: lload 2
      // 40f: pop2
      // 410: pop2
      // 411: checkcast net/minecraft/class_151
      // 414: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 417: athrow
      // 418: aload 11
      // 41a: astore 5
      // 41c: iload 8
      // 41e: goto 42b
      // 421: iinc 9 1
      // 424: iload 9
      // 426: goto 07f
      // 429: iload 8
      // 42b: ifeq 469
      // 42e: ldc2_w -8922777615137922851
      // 431: lload 2
      // 432: pop2
      // 433: pop2
      // 434: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 437: ldc2_w -8925661362103140334
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: invokevirtual net/minecraft/class_310.method_1548 ()Lnet/minecraft/class_320;
      // 440: ldc2_w -8922997947487830937
      // 443: lload 2
      // 444: pop2
      // 445: pop2
      // 446: invokevirtual net/minecraft/class_320.method_1676 ()Ljava/lang/String;
      // 449: goto 459
      // 44c: ldc2_w -8923319136933036751
      // 44f: lload 2
      // 450: pop2
      // 451: pop2
      // 452: checkcast net/minecraft/class_151
      // 455: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 458: athrow
      // 459: astore 9
      // 45b: new org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 45e: dup
      // 45f: aload 9
      // 461: aload 6
      // 463: aload 5
      // 465: invokespecial org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 468: areturn
      // 469: iload 7
      // 46b: ifeq 4a2
      // 46e: new org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 471: dup
      // 472: aload 6
      // 474: ldc2_w -8922777615137922851
      // 477: lload 2
      // 478: pop2
      // 479: pop2
      // 47a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 47d: ldc2_w -8925661362103140334
      // 480: lload 2
      // 481: pop2
      // 482: pop2
      // 483: invokevirtual net/minecraft/class_310.method_1548 ()Lnet/minecraft/class_320;
      // 486: ldc2_w -8922997947487830937
      // 489: lload 2
      // 48a: pop2
      // 48b: pop2
      // 48c: invokevirtual net/minecraft/class_320.method_1676 ()Ljava/lang/String;
      // 48f: aload 5
      // 491: invokespecial org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 494: areturn
      // 495: ldc2_w -8923319136933036751
      // 498: lload 2
      // 499: pop2
      // 49a: pop2
      // 49b: checkcast net/minecraft/class_151
      // 49e: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a1: athrow
      // 4a2: new org/rusherhack/client/api/utils/objects/PlayerMessage
      // 4a5: dup
      // 4a6: aload 6
      // 4a8: aload 5
      // 4aa: invokespecial org/rusherhack/client/api/utils/objects/PlayerMessage.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 4ad: areturn
   }

   public String getMessage() {
      long var1 = a ^ 21873795756377L;
      long var10001 = 2752316259341838004L;
      return this.Є;
   }

   public static void ź(boolean var0) {
      І = var0;
   }

   public static boolean я() {
      return І;
   }

   public static boolean К() {
      boolean var0 = я();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var9 = a ^ 15294896004126L;
      a();
      long var10001 = -8397963929183786703L;
      ź(true);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "·XÎBüPB1\u009aVT°U¿¼\u0013\u0018+È\u009c\u0083tÉü\u009dºOÏþ\u001c/\u001ds\u001e@\u0095uÇ\u009aä±\u0010\u0018è¼àâ>¼õ\u00ad\u0081pò\\á\u0017:";
      int var6 = "·XÎBüPB1\u009aVT°U¿¼\u0013\u0018+È\u009c\u0083tÉü\u009dºOÏþ\u001c/\u001ds\u001e@\u0095uÇ\u009aä±\u0010\u0018è¼àâ>¼õ\u00ad\u0081pò\\á\u0017:"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var12 = -1;
         var7[var5++] = var14;
         if ((var2 += var3) >= var6) {
            c = var7;
            d = new String[3];
            return;
         }

         var3 = var4.charAt(var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29598;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerMessage", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerMessage" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 55;
               case 1 -> 0;
               case 2 -> 6;
               case 3 -> 15;
               case 4 -> 41;
               case 5 -> 38;
               case 6 -> 16;
               case 7 -> 7;
               case 8 -> 35;
               case 9 -> 43;
               case 10 -> 31;
               case 11 -> 1;
               case 12 -> 22;
               case 13 -> 9;
               case 14 -> 21;
               case 15 -> 39;
               case 16 -> 46;
               case 17 -> 13;
               case 18 -> 17;
               case 19 -> 51;
               case 20 -> 53;
               case 21 -> 28;
               case 22 -> 59;
               case 23 -> 23;
               case 24 -> 54;
               case 25 -> 61;
               case 26 -> 33;
               case 27 -> 60;
               case 28 -> 63;
               case 29 -> 44;
               case 30 -> 8;
               case 31 -> 50;
               case 32 -> 37;
               case 33 -> 29;
               case 34 -> 57;
               case 35 -> 62;
               case 36 -> 32;
               case 37 -> 25;
               case 38 -> 24;
               case 39 -> 26;
               case 40 -> 36;
               case 41 -> 18;
               case 42 -> 58;
               case 43 -> 2;
               case 44 -> 30;
               case 45 -> 11;
               case 46 -> 20;
               case 47 -> 42;
               case 48 -> 27;
               case 49 -> 5;
               case 50 -> 56;
               case 51 -> 47;
               case 52 -> 48;
               case 53 -> 40;
               case 54 -> 45;
               case 55 -> 10;
               case 56 -> 49;
               case 57 -> 34;
               case 58 -> 3;
               case 59 -> 52;
               case 60 -> 12;
               case 61 -> 14;
               case 62 -> 4;
               default -> 19;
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

   private static void a() {
      f[0] = "Xu)\u0004\u0002\u0010Sz8K\u007f\b@}1\u0002";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = char.class;
      g[2] = "java/lang/Character";
      f[3] = "i]\u0005Ai9uG\u0007\u001ds-eDL\fw%cA\u0016Az<o\u0001\u0017\u001br u\u0001\r\rq)e[\u0011AK gV\u0007\u001dV)u\\\u0003\b~";
      f[4] = "\u000bi<N?K\u000bi+\u00123D\u0011\"+\f3Q\u0016SyUc";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "\u000b\bWp=\u001e~(\\\u007f,Q\u00030Ox%\u0018k";
      f[8] = "sZ5^8-sZ\"\u00024\"i\u0011\"\u001c47n`rAe";
      f[9] = "\u0004).aWW\u0004)9=[X\u001eb9#[M\u0019\u0013i}\n";
      f[10] = "_d\n\u0019*\u0014_d\u001dE&\u001bE/\u001d[&\u000eB^I\u0003q";
      f[11] = "t)#TA\u001bj!9\u001b&\u001a{:4A\u0000\u001c";
      f[12] = "UP\u0006K\n.^_\u0017\u0004k UT\u0013^";
      f[13] = "4\u0007[J\u0004%=\tX\u0003G+\"\u001c^\b\u0000(y/W\t\f\u001a%\u0007P\r\u0005/";
      f[14] = "\u0007\u001aZX\\`\f\u0015K\u00171d\f\t\u007f\\\u0003y\b\u0015O\\";
      f[15] = "9wkK\u0010A'\u007fq\u0004}[?zxIJ]<x";
      f[16] = "\u0006nL\u0016\u001a\u0019\ra]Yy\u0014\u0018g";
      f[17] = "\b\u000bt j2\u0014\u0011v|p&\u0004\u0012=mt.\u0002\u0017g y7\u000eWfzq+\u0014W|lr\"\u0004\r` H+\u0006\u0000v|Q)\u0017\fg";
      f[18] = "\u001ck\u0017JPD\u0000q\u0015\u0016JP\u0010r^\u0007MC\u00167\u0013\u000bO\\\u0012w\u0014Ja^\u001et\u0011\nFd\u0007p\u001c\u0017";
      f[19] = "Z\fR4^DF\u0016PhDPV\u0015\u001by@XP\u0010A4MA\\PFc_EP\u0013\u001bS\u007fTG\bPh\u007fET\nP";
      f[20] = "\u0016wPf\n`\nmR:\u0010t\u001an\u0019+\u0014|\u001ckCf\u0019e\u0010+p$\u0017w\u0018iD";
      f[21] = "==\u0015\u0006|<==\u0002Zp3'v\u0002Dp& \u0007W\u001c!";
      f[22] = "hW\t&4\u001etM\u000bz.\ndN@k*\u0002bK\u001a&'\u001bn\u000b\u001cm(\u000fbW@L4\nph\u0001l#";
      f[23] = "d>T\u0017Y+x$VKC?h'\u001dZG7n\"G\u0017J.bbaLX6n>{XH5J\u001cz";
      f[24] = "o\u00183|\u0016\u0014o\u001es8-ӷU\u00165iA\u0002+B&}";
      f[25] = "u\u000e(\u0016HH!\u001d<zUN!\u00119z\u001eH(\u001c#\u0004J[<py\nRDu\u001fz\u0005U\tE";
      f[26] = "\taW+O\u001bTm\u0003:uGZ!^%\u0019u\u000e`\u0002ru\u001c]<U\"IX[mDB";
      f[27] = "\u001f8+\n%?K+?f(!F<\u000f\u001aCxCy{\u001b;;]|=fz!\u001e|'\\)-TwF";
      f[28] = "k\\4\u0002 j6P`\u0013\u001a=4\r9\u0007MjjZak%o3\u001c-\u0014di,\u0004";
      f[29] = "\u0002C\u0018\u0015\u0010hVP\fy\u001boOT\u0011\u00027yTZ\u000f\u0014=\u007fIPuI\b{^[\u000b\u001d\u001bo2\u0006\u0012\u0010I\u007fXB\u001f\u0006\u0017\u0016";
      f[30] = "WB.\u00052 \u0003Q:i98\u000bG\u001c\b(>g\f=\u000488\u0019X.\u0010Te\u0000U|\u0000>!\rC\"i";
      f[31] = "\u000f\u0001&?f(\f\u0012!)\u0019~]\u0003&G)aV\u0011%8x!_\u000fZ";
      f[32] = "*1s\u000fXSv;%\t5\treqh\u0005\u0011vlz\u0016Q\u0002b\u0000";
      f[33] = ",[+*d\u0006xH?Fy\u0005v^:<c\u001es%\u007f*=Ea]<48\u0003\u001c\u001c*y?\u0005d_4|yx,[+*d\u0006xH?F";
      f[34] = "z\u0005\u0017\u0000\u001es.\u0016\u0003l\u0002`2\u001f\u0013\u0007\u0015\r#F\u0013W\t2{\u0000KVxdw\u0012A\u001dG<1J@lHs'\u0017\u001c\u0012\u001c`3{";
      f[35] = "uKnxC\t~M`.;\u0017`@{{G\u0011f->`G\u000ec\u001d=s@\u0018\u001c";
      f[36] = "\u0012:DOC\n\u0011)CY<ZD3~ZLF-s_^\u0003SG7RH]:";
      f[37] = "rq:yTv\"f;6>lyyW?R6%b/|L3c\u001fnj\u00014eg-t\u0004r\u0018&;9\u0003t`e%<E\t";
      f[38] = "\u0014@+-MQ@S?APRNE:;JIK>\u007f-\u0014\u0012YF<3\u0011T$\u000e8,GIZZ+8+";
      f[39] = "v_\u0007L@2vR\u0013^!Ԟ\u001c\u0010\u001cLM%bD\u000fX!";
      f[40] = "T sqm\u0011T&35Vѭn.ud:\u0007\u0010zfp";
      f[41] = "}\u000fn\u0000 >)\u001czl::,\u0014\u0003\\8-!\u0017}\b+9M";
      f[42] = "Fjd|z\u001fTyx9\u0007S-;cjk\u0019Sop~\u0007OSfqay\u001b@r\u001d";
      f[43] = "$xn+aHpkzG{QPa|*}}}}nG7Hyje9c[m\u0006";
      f[44] = "\u0016\u007f;q\u0003iFpzbib\u0017~Bg\rl\u001co]e\u0000|\u0017x~\u0001\u0000k\u0015h}~\u000bm\u001b>\u0005";
      f[45] = "\u001c.\u000f+!d\u001c(Oo\u001aŦ&+\u0010:%}Lo\u001d,{\u0014\u001al\u0014.$h\u001c-Fm\u001a";
      f[46] = "H\u001a\u0012o`%\u001c\t\u0006\u0003b6\u001e\u000b\u0003c\u0006b\u0014[B~~!\n^\u0004\u0003";
      f[47] = "oC\u001c%Z,;P\bIW59A\u0018(Z)_TL \u0007#`\f\nx\u0006RdZ\u0018vU8 W\u000e(<";
      f[48] = "F`#r!-\u0002frcAt\u0015v\"~-FA4}'A!\u0006g.\u007f?u\u0015sB";
      f[49] = "_QWY.\u0002\u000bBC53\u0000\u0006UFN\u0017\u001d\u0013O:\u00056\u0011\u0003IDQ%\u0005o\u0014]\\w\u0015\u0005PPJ)|";
      f[50] = "\u0005m\u000bLaxQ~\u001f f`Y~\u0016gi\u0006\u0005m\u000bLaxQ~\u001f >j\n.\u001bX}t\u000fhf";
      f[51] = "p&\u00112\f\u0001\")\n53\u0001wTIbZ\r&m\u0014n\u000e\u001c";
      f[52] = "1\u001b\u001f6Q~1\u001d_rjg\u000b\u001e\t$T3d\u001d\u001ap\n\u000e0K\rpWa3XY.j";
      f[53] = "/PGi\u0018\u0010)\u0016\u0005~\u007f\n/U\u001a`\u00138x\u0018D9\u007f^sF\u001djC\u0002y\u0010\u001b\u0007";
      f[54] = "_%?f\u0013X\u000e4=}k\n1v{t\u0007@O\"h`k\u0016O+i\u007f\u0015B\\?\u0005";
      f[55] = "HOM]LQL\u000fH\u0000 FJ\u000fq\fZWJ\tq\u001dIUJsF\u001c\u001eYM\u0017\u0016\u0013_J'";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(887674235086829L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(887674235086829L, 0L);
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
               var23 = b(887674235086829L, 0L);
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
         if (var8 != 'q' && var8 != 'L' && var8 != 238 && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerMessage" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
