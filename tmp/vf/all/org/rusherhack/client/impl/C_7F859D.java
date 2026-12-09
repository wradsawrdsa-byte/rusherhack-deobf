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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_7F859D extends Command {
   private static final long b = C_D10D50.a(-5083793089101734030L, -2219325849019099084L, MethodHandles.lookup().lookupClass()).a(174894279435534L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[55];
   private static final String[] l = new String[55];

   public C_7F859D() {
      long var1 = b ^ 5801995272431L;
      short var10003 = 3178;
      long var10004 = 4291090322695285692L ^ var1;
      String var3 = C_1DE792.Ǥ("];Y1E");
      short var8 = 12665;
      long var10005 = 2563052383746578094L ^ var1;
      super(var3, C_50E836.ˤ("IPqPmZoA=]rGtOr[iTqYd"));
      int var4 = 1;
      String[] var10001 = new String[3];
      var4 = (boolean)1;
      var4 = 5 >> 3;
      boolean var12 = true;
      short var9 = 30811;
      var10005 = 7143208743467229071L ^ var1;
      var10005 = 4298751733980945712L;
      var10001[var4] = C_1DE792.Ǥ("0Z*\\\"Z6A9Y,E");
      var4 = 5 >> 2;
      int var15 = 5 >> 2;
      short var10 = 15019;
      var10005 = 9013543010841156987L ^ var1;
      var10005 = 4300249904346209397L;
      var10001[var4] = C_50E836.ˤ("]rGtOr[iTqVq\\m");
      boolean var18 = true;
      short var11 = 17448;
      var10005 = 5608287556603094013L ^ var1;
      var10005 = 4298751733980945712L;
      var10001[2] = C_1DE792.Ǥ("0Z*\\\"Z6A9Y");
      c<"z">(this, var10001, 4299603957658169055L, var1);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"distance"})
   public String ԃ(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7F859D.b J
      // 003: ldc2_w 79029600550467
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4973388351090782513
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w 4972259496581065324
      // 019: lload 3
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: aload 5
      // 021: ifnull 059
      // 024: ldc2_w 4973336552476368436
      // 027: lload 3
      // 028: pop2
      // 029: pop2
      // 02a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02d: ifnull 07a
      // 030: goto 040
      // 033: ldc2_w 4973878486355974464
      // 036: lload 3
      // 037: pop2
      // 038: pop2
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: ldc2_w 4972259496581065324
      // 043: lload 3
      // 044: pop2
      // 045: pop2
      // 046: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 049: goto 059
      // 04c: ldc2_w 4973878486355974464
      // 04f: lload 3
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ldc2_w 4975138955797915263
      // 05c: lload 3
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 062: aload 5
      // 064: ifnull 0c2
      // 067: ifnonnull 0a7
      // 06a: goto 07a
      // 06d: ldc2_w 4973878486355974464
      // 070: lload 3
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: new org/rusherhack/core/command/exceptions/ValidationException
      // 07d: dup
      // 07e: sipush 15284
      // 081: ldc2_w 7826983644781552330
      // 084: lload 3
      // 085: lxor
      // 086: pop2
      // 087: pop
      // 088: ldc "<enc:56569e4f>"
      // 08a: ldc2_w 4972479933540262617
      // 08d: lload 3
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/String
      // 093: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 096: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 099: athrow
      // 09a: ldc2_w 4973878486355974464
      // 09d: lload 3
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: ldc2_w 4972259496581065324
      // 0aa: lload 3
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b0: ldc2_w 4975138955797915263
      // 0b3: lload 3
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b9: ldc2_w 4974803664528667961
      // 0bc: lload 3
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 0c2: ifnull 0db
      // 0c5: bipush 3
      // 0c6: bipush 5
      // 0c7: iand
      // 0c8: dup
      // 0c9: dup
      // 0ca: pop2
      // 0cb: goto 0df
      // 0ce: ldc2_w 4973878486355974464
      // 0d1: lload 3
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: bipush 0
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: istore 7
      // 0e1: iload 7
      // 0e3: ifeq 111
      // 0e6: ldc2_w 4972259496581065324
      // 0e9: lload 3
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef: ldc2_w 4975138955797915263
      // 0f2: lload 3
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f8: ldc2_w 4974803664528667961
      // 0fb: lload 3
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 101: goto 123
      // 104: ldc2_w 4973878486355974464
      // 107: lload 3
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: ldc2_w 4972259496581065324
      // 114: lload 3
      // 115: pop2
      // 116: pop2
      // 117: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11a: ldc2_w 4975138955797915263
      // 11d: lload 3
      // 11e: pop2
      // 11f: pop2
      // 120: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 123: astore 0
      // 124: iload 7
      // 126: aload 5
      // 128: ifnull 16b
      // 12b: ifeq 15e
      // 12e: goto 13e
      // 131: ldc2_w 4973878486355974464
      // 134: lload 3
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: sipush 430
      // 141: ldc2_w 1292957754246337710
      // 144: lload 3
      // 145: lxor
      // 146: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/C_7F859D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: bipush 1
      // 14c: dup
      // 14d: pop2
      // 14e: goto 16e
      // 151: ldc2_w 4973878486355974464
      // 154: lload 3
      // 155: pop2
      // 156: pop2
      // 157: checkcast net/minecraft/class_151
      // 15a: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15d: athrow
      // 15e: sipush 26669
      // 161: ldc2_w 5203889004725468460
      // 164: lload 3
      // 165: lxor
      // 166: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/C_7F859D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: istore 8
      // 170: dload 1
      // 171: iload 8
      // 173: i2d
      // 174: ddiv
      // 175: ldc2_w 4975278726315453278
      // 178: lload 3
      // 179: pop2
      // 17a: pop2
      // 17b: invokestatic java/lang/Math.abs (D)D
      // 17e: ldc2_w 4973837790177191619
      // 181: lload 3
      // 182: pop2
      // 183: pop2
      // 184: invokestatic java/lang/Math.ceil (D)D
      // 187: d2i
      // 188: istore 8
      // 18a: bipush 3
      // 18b: bipush 3
      // 18c: ixor
      // 18d: bipush 1
      // 18e: dup
      // 18f: pop2
      // 190: dup
      // 191: istore 9
      // 193: iload 8
      // 195: bipush 3
      // 196: bipush 1
      // 197: ishr
      // 198: dup
      // 199: dup
      // 19a: pop2
      // 19b: isub
      // 19c: if_icmpge 2ad
      // 19f: iload 7
      // 1a1: ifeq 256
      // 1a4: goto 1b4
      // 1a7: ldc2_w 4973878486355974464
      // 1aa: lload 3
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast net/minecraft/class_151
      // 1b0: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b3: athrow
      // 1b4: ldc2_w 4972259496581065324
      // 1b7: lload 3
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bd: ldc2_w 4975138955797915263
      // 1c0: lload 3
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1c6: ldc2_w 4974147626670998262
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1cf: new net/minecraft/class_2833
      // 1d2: dup
      // 1d3: aload 0
      // 1d4: ldc2_w 4974949207509484061
      // 1d7: lload 3
      // 1d8: pop2
      // 1d9: pop2
      // 1da: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 1dd: aload 0
      // 1de: ldc2_w 4974160103596975274
      // 1e1: lload 3
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 1e7: aload 0
      // 1e8: ldc2_w 4972194442347748509
      // 1eb: lload 3
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 1f1: aload 0
      // 1f2: ldc2_w 4973289729560435337
      // 1f5: lload 3
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 1fb: invokespecial net/minecraft/class_2833.<init> (Lnet/minecraft/class_243;FFZ)V
      // 1fe: ldc2_w 4973654401055239229
      // 201: lload 3
      // 202: pop2
      // 203: pop2
      // 204: checkcast net/minecraft/class_2596
      // 207: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 20a: aload 5
      // 20c: ifnonnull 2a5
      // 20f: goto 21f
      // 212: ldc2_w 4973878486355974464
      // 215: lload 3
      // 216: pop2
      // 217: pop2
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: ldc2_w 4973777796767625055
      // 222: lload 3
      // 223: pop2
      // 224: pop2
      // 225: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 228: ifeq 24c
      // 22b: goto 23b
      // 22e: ldc2_w 4973878486355974464
      // 231: lload 3
      // 232: pop2
      // 233: pop2
      // 234: checkcast net/minecraft/class_151
      // 237: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23a: athrow
      // 23b: bipush 0
      // 23c: goto 24d
      // 23f: ldc2_w 4973878486355974464
      // 242: lload 3
      // 243: pop2
      // 244: pop2
      // 245: checkcast net/minecraft/class_151
      // 248: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24b: athrow
      // 24c: bipush 1
      // 24d: ldc2_w 4973511346511227861
      // 250: lload 3
      // 251: pop2
      // 252: pop2
      // 253: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 256: ldc2_w 4972259496581065324
      // 259: lload 3
      // 25a: pop2
      // 25b: pop2
      // 25c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25f: ldc2_w 4975138955797915263
      // 262: lload 3
      // 263: pop2
      // 264: pop2
      // 265: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 268: ldc2_w 4974147626670998262
      // 26b: lload 3
      // 26c: pop2
      // 26d: pop2
      // 26e: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 271: new net/minecraft/class_2828$class_5911
      // 274: dup
      // 275: bipush 4
      // 276: bipush 5
      // 277: ixor
      // 278: dup
      // 279: dup
      // 27a: pop2
      // 27b: ldc2_w 4972259496581065324
      // 27e: lload 3
      // 27f: pop2
      // 280: pop2
      // 281: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 284: ldc2_w 4975138955797915263
      // 287: lload 3
      // 288: pop2
      // 289: pop2
      // 28a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 28d: ldc2_w 4975142748812185498
      // 290: lload 3
      // 291: pop2
      // 292: pop2
      // 293: getfield net/minecraft/class_1297.field_5976 Z
      // 296: invokespecial net/minecraft/class_2828$class_5911.<init> (ZZ)V
      // 299: ldc2_w 4973654401055239229
      // 29c: lload 3
      // 29d: pop2
      // 29e: pop2
      // 29f: checkcast net/minecraft/class_2596
      // 2a2: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2a5: iinc 9 1
      // 2a8: iload 9
      // 2aa: goto 193
      // 2ad: ldc2_w 4972259496581065324
      // 2b0: lload 3
      // 2b1: pop2
      // 2b2: pop2
      // 2b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b6: ldc2_w 4975138955797915263
      // 2b9: lload 3
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2bf: ldc2_w 4972035881474442951
      // 2c2: lload 3
      // 2c3: pop2
      // 2c4: pop2
      // 2c5: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 2c8: fneg
      // 2c9: f2d
      // 2ca: ldc2_w 4974018709617168949
      // 2cd: lload 3
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: invokestatic java/lang/Math.toRadians (D)D
      // 2d3: dstore 9
      // 2d5: aload 5
      // 2d7: ifnull 399
      // 2da: iload 7
      // 2dc: aload 0
      // 2dd: ldc2_w 4973530749460558995
      // 2e0: lload 3
      // 2e1: pop2
      // 2e2: pop2
      // 2e3: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 2e6: dload 9
      // 2e8: ldc2_w 4973730999600263161
      // 2eb: lload 3
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: invokestatic java/lang/Math.sin (D)D
      // 2f1: dload 1
      // 2f2: dmul
      // 2f3: dadd
      // 2f4: aload 0
      // 2f5: dup_x2
      // 2f6: ldc2_w 4972069074662792565
      // 2f9: lload 3
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 2ff: aload 0
      // 300: ldc2_w 4972386475203240913
      // 303: lload 3
      // 304: pop2
      // 305: pop2
      // 306: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 309: dload 9
      // 30b: ldc2_w 4973169763023569193
      // 30e: lload 3
      // 30f: pop2
      // 310: pop2
      // 311: invokestatic java/lang/Math.cos (D)D
      // 314: dload 1
      // 315: dmul
      // 316: dadd
      // 317: ldc2_w 4975343654375728823
      // 31a: lload 3
      // 31b: pop2
      // 31c: pop2
      // 31d: invokevirtual net/minecraft/class_1297.method_5814 (DDD)V
      // 320: ifeq 39e
      // 323: goto 333
      // 326: ldc2_w 4973878486355974464
      // 329: lload 3
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_151
      // 32f: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 332: athrow
      // 333: ldc2_w 4972259496581065324
      // 336: lload 3
      // 337: pop2
      // 338: pop2
      // 339: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 33c: ldc2_w 4975138955797915263
      // 33f: lload 3
      // 340: pop2
      // 341: pop2
      // 342: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 345: ldc2_w 4974147626670998262
      // 348: lload 3
      // 349: pop2
      // 34a: pop2
      // 34b: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 34e: new net/minecraft/class_2833
      // 351: dup
      // 352: aload 0
      // 353: ldc2_w 4974949207509484061
      // 356: lload 3
      // 357: pop2
      // 358: pop2
      // 359: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 35c: aload 0
      // 35d: ldc2_w 4974160103596975274
      // 360: lload 3
      // 361: pop2
      // 362: pop2
      // 363: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 366: aload 0
      // 367: ldc2_w 4972194442347748509
      // 36a: lload 3
      // 36b: pop2
      // 36c: pop2
      // 36d: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 370: aload 0
      // 371: ldc2_w 4973289729560435337
      // 374: lload 3
      // 375: pop2
      // 376: pop2
      // 377: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 37a: invokespecial net/minecraft/class_2833.<init> (Lnet/minecraft/class_243;FFZ)V
      // 37d: ldc2_w 4973654401055239229
      // 380: lload 3
      // 381: pop2
      // 382: pop2
      // 383: checkcast net/minecraft/class_2596
      // 386: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 389: goto 399
      // 38c: ldc2_w 4973878486355974464
      // 38f: lload 3
      // 390: pop2
      // 391: pop2
      // 392: checkcast net/minecraft/class_151
      // 395: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 398: athrow
      // 399: aload 5
      // 39b: ifnonnull 41b
      // 39e: ldc2_w 4972259496581065324
      // 3a1: lload 3
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a7: ldc2_w 4975138955797915263
      // 3aa: lload 3
      // 3ab: pop2
      // 3ac: pop2
      // 3ad: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3b0: ldc2_w 4974147626670998262
      // 3b3: lload 3
      // 3b4: pop2
      // 3b5: pop2
      // 3b6: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 3b9: new net/minecraft/class_2828$class_2829
      // 3bc: dup
      // 3bd: aload 0
      // 3be: ldc2_w 4973530749460558995
      // 3c1: lload 3
      // 3c2: pop2
      // 3c3: pop2
      // 3c4: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 3c7: aload 0
      // 3c8: ldc2_w 4972069074662792565
      // 3cb: lload 3
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 3d1: aload 0
      // 3d2: ldc2_w 4972386475203240913
      // 3d5: lload 3
      // 3d6: pop2
      // 3d7: pop2
      // 3d8: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 3db: bipush 3
      // 3dc: bipush 1
      // 3dd: ishr
      // 3de: dup
      // 3df: dup
      // 3e0: pop2
      // 3e1: ldc2_w 4972259496581065324
      // 3e4: lload 3
      // 3e5: pop2
      // 3e6: pop2
      // 3e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ea: ldc2_w 4975138955797915263
      // 3ed: lload 3
      // 3ee: pop2
      // 3ef: pop2
      // 3f0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3f3: ldc2_w 4975142748812185498
      // 3f6: lload 3
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: getfield net/minecraft/class_1297.field_5976 Z
      // 3fc: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 3ff: ldc2_w 4973654401055239229
      // 402: lload 3
      // 403: pop2
      // 404: pop2
      // 405: checkcast net/minecraft/class_2596
      // 408: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 40b: goto 41b
      // 40e: ldc2_w 4973878486355974464
      // 411: lload 3
      // 412: pop2
      // 413: pop2
      // 414: checkcast net/minecraft/class_151
      // 417: invokestatic org/rusherhack/client/impl/C_7F859D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41a: athrow
      // 41b: sipush 11393
      // 41e: ldc2_w 3810658813537760764
      // 421: lload 3
      // 422: lxor
      // 423: pop2
      // 424: pop
      // 425: ldc_w "<enc:3fe94bea>"
      // 428: ldc2_w 4973233252679361436
      // 42b: lload 3
      // 42c: pop2
      // 42d: pop2
      // 42e: checkcast java/lang/String
      // 431: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 434: bipush 3
      // 435: bipush 1
      // 436: ishr
      // 437: dup
      // 438: dup
      // 439: pop2
      // 43a: anewarray 287
      // 43d: bipush 1
      // 43e: dup
      // 43f: pop2
      // 440: dup
      // 441: bipush 3
      // 442: bipush 3
      // 443: ixor
      // 444: bipush 1
      // 445: dup
      // 446: pop2
      // 447: dload 1
      // 448: ldc2_w 4975065307261890831
      // 44b: lload 3
      // 44c: pop2
      // 44d: pop2
      // 44e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 451: aastore
      // 452: ldc2_w 4972176243422983568
      // 455: lload 3
      // 456: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_7F859D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: areturn
   }

   static {
      d();
      long var11 = b ^ 9409414495960L;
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
      String var17 = "à\nR ¸xýÃýxTki\u0083Ó\u0019£Ð\u009aÆÞ\\¸Í\u0018+p1Fhí\u0005f ²)Ô\u009ci]¼æKÐ`2)V¸\u0010°\u0096¸ãÓ-^AH½A}Õ\f¥n(\tVäfnL¦CÁ\u0006Ý¨\u0000\u0097Ib\u008cD1\u000eJ+\u000f\u009aHÞ\n_q?\u0090\u001d\u0090á\u008eýÓÃ=É \bÍM§Ær\u0086Ñ\u0004\u0081y\u007f\u0010\u0081B2ø¼+FÑbÓ=\u001f ©Òuò\u0099\u0018";
      int var19 = "à\nR ¸xýÃýxTki\u0083Ó\u0019£Ð\u009aÆÞ\\¸Í\u0018+p1Fhí\u0005f ²)Ô\u009ci]¼æKÐ`2)V¸\u0010°\u0096¸ãÓ-^AH½A}Õ\f¥n(\tVäfnL¦CÁ\u0006Ý¨\u0000\u0097Ib\u008cD1\u000eJ+\u000f\u009aHÞ\n_q?\u0090\u001d\u0090á\u008eýÓÃ=É \bÍM§Ær\u0086Ñ\u0004\u0081y\u007f\u0010\u0081B2ø¼+FÑbÓ=\u001f ©Òuò\u0099\u0018"
         .length();
      char var16 = 24;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     c = var20;
                     d = new String[7];
                     j = new HashMap(13);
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
                     String var4 = "ìçÃÐiúÌ \u0002Êw6\u0082bÆç";
                     int var5 = "ìçÃÐiúÌ \u0002Êw6\u0082bÆç".length();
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

                     h = var6;
                     i = new Integer[2];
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

                  var17 = "é¾í\u0003ñ¹!%\f³Ó\u001at%Öñor¸&´´\u0013N>1ã¡l£ò\u0089AB-QÐ´Vp\u000bê4rë´Odn¡kjµhZ1Põ\u0003¡úÙ³9\u000b\u0095ÿÊ\u0010&\u0004C Ö\u0082\t2\u008aSE \u001dF®,\u0092<7\u00878Ä\u000eu\u0099¨¤ÿ}²ðO\u0090¹áGêzàéåø¿\u0000õÐËâW²'Á©Xã\f_³\t\u0083;ÕÂ\u0014²0<\u0005";
                  var19 = "é¾í\u0003ñ¹!%\f³Ó\u001at%Öñor¸&´´\u0013N>1ã¡l£ò\u0089AB-QÐ´Vp\u000bê4rë´Odn¡kjµhZ1Põ\u0003¡úÙ³9\u000b\u0095ÿÊ\u0010&\u0004C Ö\u0082\t2\u008aSE \u001dF®,\u0092<7\u00878Ä\u000eu\u0099¨¤ÿ}²ðO\u0090¹áGêzàéåø¿\u0000õÐËâW²'Á©Xã\f_³\t\u0083;ÕÂ\u0014²0<\u0005"
                     .length();
                  var16 = '8';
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

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23668;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_7F859D", var10);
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
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7F859D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20492;
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_7F859D", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7F859D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 1;
               case 1 -> 3;
               case 2 -> 17;
               case 3 -> 56;
               case 4 -> 28;
               case 5 -> 5;
               case 6 -> 27;
               case 7 -> 10;
               case 8 -> 26;
               case 9 -> 25;
               case 10 -> 49;
               case 11 -> 43;
               case 12 -> 34;
               case 13 -> 9;
               case 14 -> 15;
               case 15 -> 47;
               case 16 -> 54;
               case 17 -> 7;
               case 18 -> 12;
               case 19 -> 24;
               case 20 -> 16;
               case 21 -> 58;
               case 22 -> 62;
               case 23 -> 44;
               case 24 -> 50;
               case 25 -> 60;
               case 26 -> 0;
               case 27 -> 55;
               case 28 -> 8;
               case 29 -> 18;
               case 30 -> 46;
               case 31 -> 22;
               case 32 -> 37;
               case 33 -> 35;
               case 34 -> 4;
               case 35 -> 51;
               case 36 -> 2;
               case 37 -> 20;
               case 38 -> 40;
               case 39 -> 52;
               case 40 -> 31;
               case 41 -> 42;
               case 42 -> 41;
               case 43 -> 11;
               case 44 -> 13;
               case 45 -> 21;
               case 46 -> 39;
               case 47 -> 63;
               case 48 -> 38;
               case 49 -> 29;
               case 50 -> 57;
               case 51 -> 6;
               case 52 -> 53;
               case 53 -> 61;
               case 54 -> 32;
               case 55 -> 36;
               case 56 -> 19;
               case 57 -> 33;
               case 58 -> 30;
               case 59 -> 23;
               case 60 -> 14;
               case 61 -> 59;
               case 62 -> 45;
               default -> 48;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      k[0] = "K\u001dx\u000eD2K\u001doRH=QVoLH(V';\u0014\u001f";
      k[1] = "qPFdc\u0003qPQ8o\fk\u001bQ&o\u0019lj\u0003x7]";
      k[2] = "<@x(SV7Oig9U#Cb,";
      k[3] = double.class;
      l[3] = "java/lang/Double";
      k[4] = "1I2\u000b(\u001d1I%W$\u0012+\u0002%I$\u0007,st\u0011v";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "\u000bv'\u000b\u0010o\u000bv0W\u001c`\u0011=0I\u001cu\u0016L`\u0014M";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "\u0000NQ?5\u0016\u000bA@pV\u001b\u001eG";
      k[9] = "\r\u001f>O9h\u0011\u0005<\u0013#|\u0001\u0006w\u0002't\u0007\u0003-O\"p\u0012\u0001w\u0013.s\u0006\b+Oժ";
      k[10] = "SS<Si\u0002X\\-\u001c\u0014\u001aK[$U";
      k[11] = "M:\u000f]DAM:\u0018\u0001HNWq\u0018\u001fH[P\u0000M@\u0011";
      k[12] = "yz\u000b\u001f!\fe`\tC;\u0018ucBR<\u000bs&\u001fT'\r\u007ff\u000b\u001f\u0000\u001cb|\u0005_4";
      k[13] = "\u0003\u000fEhu\u0018\u001f\u0015G4o\f\u000f\u0016\f%k\u0004\t\u0013Vhn\u0000\u001c\u0011\fž";
      k[14] = "d\u0018\u001a)xcd\u0018\rutl~S\rktyy\"X4!";
      k[15] = "`\u001e\u007f'\u0011+`\u001eh{\u001d$zUhe\u001d1}$9<Et";
      k[16] = ":>cYu^&$a\u0005oJ6'*\u0014kB0\"pYnF% *ɻ";
      k[17] = "=u]\u0001:T=uJ]6['>JC6N O\u0018\u001af";
      k[18] = float.class;
      l[18] = "java/lang/Float";
      k[19] = "3qmB\u0012GFQfM\u0003\b'_mF\u0007RS";
      k[20] = "%)\u0001\u0016\u000eI93\u0003J\u0014])0H[\u0010U/5\u0012\u0016\u001dL#u!T\u0013^+7\u0015";
      k[21] = "N<w0\u001exR&ul\u0004lB%>}\u0000dD d0Ψ";
      k[22] = "w2X\u0003a\u0019k(Z_{\r{+\u0011N|\u001e}n\\B~\u0001y.[\u0003R\u000ek4MLp\u0018[/R@r\u0002|";
      k[23] = "]f\"V!\u0018(F)Y0WU^:^9\u001e=";
      k[24] = "}\u0005\u0000_\u0014\u0016v\n\u0011\u0010u\u0018}\u0001\u0015J";
      k[25] = "cP+V\u007fja\u0007,&%x~\f.J\u0017(2Qu&;qk\npJ{-<l";
      k[26] = "\u000b@v:pmLYvxI*[@4j\u000e:2\u001ewwq$\bK7b2T\u000b@v:pmLYvxI";
      k[27] = "\nYvoh8J\u0005!\t49\r]xe\u0006kJ\u0004/8QoN\fbi41AYg\t";
      k[28] = "Gz`*#bE-gZr|K\"n\r!,\u0019x\u0002ayz@<r>~&\u0018";
      k[29] = "\u001eh]U\u00064AdY\t8;Cb\u0007Tol\u001d5_8Yi@\u007f\\G[>G";
      k[30] = ",TKD\u0011pl\b\u001c\"Mq+PEN\u007f!g\t\u001e\"\u0012\"'\bR\u0018Gb2K\"\u0018\u0016lo@\u0018MVy,0\u0018\u001cX$'\nM\\MgW\r\u001a\\\u0013'8V\u001eIR\u001c";
      k[31] = "A(HxO[G*[8$C\u0016(93\u001aZD#\u0003fZO\u0007S\u00037T\u0012\fiVwAQ|";
      k[32] = "\u001c\u0007%~NhF\u0007)z6ǥ\"Z&:\rk@[)pX\t\u001d\u0005~9Tk\u001c\n4l6";
      k[33] = "~\u0003s\u0015\u0011vx\u0001`Uzl$\u0003\u0002^Dw{\b8\u000b\u0004b8x8Z\n?3Bm\u001a\u001f|C";
      k[34] = "Wb)s\u0014M\bn-/*B\nhsr}\u0015U5(\u001e\u0015JZ}y~UT\u0016;";
      k[35] = "\u001dAC+\u0019\n]\u001d\u0014ME\u000b\u001aEM!w\\Z\u0015\u0010} ]\u0003BL7P\u0002\u0004\u001e\u0014M";
      k[36] = "vVEf\": T\u00038\\ƼF\f\u001e?:\"6S\u0019cbX{\u000f\u0005cg7 \u000b\u0010\"\\";
      k[37] = "m4xM\u0000L5,)\u0006iʱ\\ht\u0007R\\>i{M\u0007>";
      k[38] = "\u0012-GvGr\u0002-\u0019`#g\u0016=GwOUF{\u0018 \u001c\u0002\u0012<N.In\u0010q\u0019 #?C?\u001c+LdG*]\u0010";
      k[39] = "=\u0019QNwf}E\u0006(+g:\u001d_D\u00190}F\u0001\u0017N0x\r\u0000Xte8\u0018C(";
      k[40] = "h\r\"\u0016UH>\u000fdH+ԫXWyOMP(\b~\u0013\u0015*";
      k[41] = ",rZ\u001c\\&*pI\\7,po+W\t')y\u0011\u0002I2j\t\u0011SGoa3D\u0013R,\u0011";
      k[42] = "\u0013Tpr#O\u001fV|o\u001dHyX-u,L\u001c\twp !\u0012\u000fp%pDCUu)\u001d";
      k[43] = "zv\u007fC@R|tl\u0003+H*lj2\u0011\u001d75~\bD]\"v\u000e\b\u0015S\u007f}4]UF<\r";
      k[44] = "Q!\u0018\u0014NAW#\u000bT%L\u000b\u0000\u0000\tDY\n!i_\u001b@T*S\n[U\u0017ZS[U\b\u001c`\u0006\u001b@Kl";
      k[45] = "\b^8d\u001ex\u000fD f|(\nN\u0012r\u001d(\u001dO \u0016\u0013}\u0001\u001a'hF8\u0002[[+D?]\u00194p@*\u001c\"";
      k[46] = "\u0006Qqk\u0011gF\r&\rMf\u0001U\u007fa\u007f0C\t%1(`\u001dRhvZl\u0007I}\r";
      k[47] = "\t\u0017\u0012\rU:\u000b@\u0015}\u0004$\u0005O\u001c*QtT\u0017p\u0014\u0006%\u000eO\u0000\u0004\u0006{\u0018";
      k[48] = ")\u000e$\u0012\u001a\u0010iRstF\u0011.\n*\u0018tFiQtD#Fl\u001au\u0004\u0019\u0013,\u000f6t";
      k[49] = "\u0002\u0006\u0017<nj\u0000Q\u0010L4x\u001fZ\u0012 \u0006.]\u0006HpQ~\u0003]\u00057#r\u0019F\u0010L";
      k[50] = "\u000f&2#\u001eiOzeEBh\b\"<)p>J~fx'n\u0014%+>Ub\u000e>>E";
      k[51] = "\u0004V@PL\u000b\u0005Y\n\u0005.\u0007\\L\u001d\u0002Ri\u0004V@PL\u000b\u0005Y\n\u0005.\u0005B\f\bTW\u0006JR\u0007k\u0011\t\u0003\r\u001a\t\u0010\u0006IXx";
      k[52] = "\u0018K<ru0X\u0017k\u0014)1\u001fO2x\u001bfX\u0014o-Lf]_mdv3\u001dJ.\u0014";
      k[53] = "K4~-M\u001aGpj4 GLJ9/\u001eO\u0019+f#\u001a\u0013";
      k[54] = "\u0007?Z\u001e.F\nb\u001bS\u0014ˆi;\u0003\u001b/H\u000b:\fQz*Vd[\u0018vHWk\u0011M\u0014";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = n(1730115133630867L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1730115133630867L, 0L);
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
                     k[var4] = var19;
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
               var23 = n(1730115133630867L, 0L);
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
         if (var8 != 'd' && var8 != 'H' && var8 != 'U' && var8 != 'A') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 195) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7F859D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
