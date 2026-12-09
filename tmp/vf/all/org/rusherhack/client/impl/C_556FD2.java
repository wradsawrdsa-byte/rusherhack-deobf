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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_556FD2 extends Command {
   private static final long b = C_D10D50.a(5297845256121079896L, -514790679518121120L, MethodHandles.lookup().lookupClass()).a(30239960267639L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[51];
   private static final String[] l = new String[51];

   public C_556FD2() {
      long var1 = b ^ 58584692675665L;
      short var10003 = 12281;
      long var10004 = 4313315734064642814L ^ var1;
      String var3 = C_78E698.ġ("q6k<w");
      short var8 = 3006;
      long var10005 = 2645782793352519354L ^ var1;
      super(var3, "Teleport vertically");
      int var4 = 1;
      String[] var10001 = new String[3];
      var4 = (boolean)1;
      var4 = 5 >> 3;
      boolean var12 = true;
      short var9 = 22203;
      var10005 = 7435488077780370361L ^ var1;
      var10005 = 5274754785816242201L;
      var10001[var4] = C_78E698.ġ("#b's<d4k!w");
      var4 = 5 >> 2;
      int var15 = 5 >> 2;
      short var10 = 9671;
      var10005 = 1562517596891132100L ^ var1;
      var10005 = 5273850675590363806L;
      var10001[var4] = "verticalclip";
      boolean var18 = true;
      short var11 = 12172;
      var10005 = 2867755919486433929L ^ var1;
      var10005 = 5274754785816242201L;
      var10001[2] = C_78E698.ġ("#b's<d4k");
      c<"ç">(this, var10001, 5274299409656186025L, var1);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"distance"})
   public String Ǆ(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_556FD2.b J
      // 003: ldc2_w 76006529751884
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 5056456813963464390
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w 5055753100072700911
      // 019: lload 3
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: aload 5
      // 021: ifnull 059
      // 024: ldc2_w 5056772292081963128
      // 027: lload 3
      // 028: pop2
      // 029: pop2
      // 02a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02d: ifnull 07a
      // 030: goto 040
      // 033: ldc2_w 5057429200472919784
      // 036: lload 3
      // 037: pop2
      // 038: pop2
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: ldc2_w 5055753100072700911
      // 043: lload 3
      // 044: pop2
      // 045: pop2
      // 046: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 049: goto 059
      // 04c: ldc2_w 5057429200472919784
      // 04f: lload 3
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ldc2_w 5053680946620472702
      // 05c: lload 3
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 062: aload 5
      // 064: ifnull 0bf
      // 067: ifnonnull 0a4
      // 06a: goto 07a
      // 06d: ldc2_w 5057429200472919784
      // 070: lload 3
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: new org/rusherhack/core/command/exceptions/ValidationException
      // 07d: dup
      // 07e: sipush 3107
      // 081: ldc2_w 7622097119248651832
      // 084: lload 3
      // 085: lxor
      // 086: pop2
      // 087: pop
      // 088: ldc "You must be in-game to use this command."
      // 08a: ldc2_w 5056710428067591555
      // 08d: lload 3
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/String
      // 093: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 096: athrow
      // 097: ldc2_w 5057429200472919784
      // 09a: lload 3
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: ldc2_w 5055753100072700911
      // 0a7: lload 3
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ad: ldc2_w 5053680946620472702
      // 0b0: lload 3
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b6: ldc2_w 5053984816376871083
      // 0b9: lload 3
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 0bf: ifnull 0d8
      // 0c2: bipush 3
      // 0c3: bipush 5
      // 0c4: iand
      // 0c5: dup
      // 0c6: dup
      // 0c7: pop2
      // 0c8: goto 0dc
      // 0cb: ldc2_w 5057429200472919784
      // 0ce: lload 3
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: bipush 0
      // 0d9: bipush 1
      // 0da: dup
      // 0db: pop2
      // 0dc: istore 7
      // 0de: iload 7
      // 0e0: ifeq 10e
      // 0e3: ldc2_w 5055753100072700911
      // 0e6: lload 3
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ec: ldc2_w 5053680946620472702
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f5: ldc2_w 5053984816376871083
      // 0f8: lload 3
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 0fe: goto 120
      // 101: ldc2_w 5057429200472919784
      // 104: lload 3
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: ldc2_w 5055753100072700911
      // 111: lload 3
      // 112: pop2
      // 113: pop2
      // 114: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 117: ldc2_w 5053680946620472702
      // 11a: lload 3
      // 11b: pop2
      // 11c: pop2
      // 11d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 120: astore 0
      // 121: iload 7
      // 123: aload 5
      // 125: ifnull 168
      // 128: ifeq 15b
      // 12b: goto 13b
      // 12e: ldc2_w 5057429200472919784
      // 131: lload 3
      // 132: pop2
      // 133: pop2
      // 134: checkcast net/minecraft/class_151
      // 137: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13a: athrow
      // 13b: sipush 11461
      // 13e: ldc2_w 3294049208314050097
      // 141: lload 3
      // 142: lxor
      // 143: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/C_556FD2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: bipush 1
      // 149: dup
      // 14a: pop2
      // 14b: goto 16b
      // 14e: ldc2_w 5057429200472919784
      // 151: lload 3
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: sipush 32394
      // 15e: ldc2_w 6655990959848023167
      // 161: lload 3
      // 162: lxor
      // 163: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/C_556FD2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: bipush 1
      // 169: dup
      // 16a: pop2
      // 16b: istore 8
      // 16d: dload 1
      // 16e: iload 8
      // 170: i2d
      // 171: ddiv
      // 172: ldc2_w 5053815470799691264
      // 175: lload 3
      // 176: pop2
      // 177: pop2
      // 178: invokestatic java/lang/Math.abs (D)D
      // 17b: ldc2_w 5057302187677457148
      // 17e: lload 3
      // 17f: pop2
      // 180: pop2
      // 181: invokestatic java/lang/Math.ceil (D)D
      // 184: d2i
      // 185: istore 8
      // 187: bipush 3
      // 188: bipush 3
      // 189: ixor
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: dup
      // 18e: istore 9
      // 190: iload 8
      // 192: bipush 5
      // 193: bipush 2
      // 194: ishr
      // 195: dup
      // 196: dup
      // 197: pop2
      // 198: isub
      // 199: if_icmpge 298
      // 19c: iload 7
      // 19e: aload 5
      // 1a0: ifnull 2d9
      // 1a3: goto 1b3
      // 1a6: ldc2_w 5057429200472919784
      // 1a9: lload 3
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast net/minecraft/class_151
      // 1af: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b2: athrow
      // 1b3: ifeq 231
      // 1b6: goto 1c6
      // 1b9: ldc2_w 5057429200472919784
      // 1bc: lload 3
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast net/minecraft/class_151
      // 1c2: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c5: athrow
      // 1c6: ldc2_w 5055753100072700911
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cf: ldc2_w 5053680946620472702
      // 1d2: lload 3
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d8: ldc2_w 5057025271642001180
      // 1db: lload 3
      // 1dc: pop2
      // 1dd: pop2
      // 1de: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1e1: new net/minecraft/class_2833
      // 1e4: dup
      // 1e5: aload 0
      // 1e6: ldc2_w 5054158764348801353
      // 1e9: lload 3
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 1ef: aload 0
      // 1f0: ldc2_w 5057506460169375772
      // 1f3: lload 3
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 1f9: aload 0
      // 1fa: ldc2_w 5057146762664530062
      // 1fd: lload 3
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 203: aload 0
      // 204: ldc2_w 5056891319930730849
      // 207: lload 3
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 20d: invokespecial net/minecraft/class_2833.<init> (Lnet/minecraft/class_243;FFZ)V
      // 210: ldc2_w 5056493575867215669
      // 213: lload 3
      // 214: pop2
      // 215: pop2
      // 216: checkcast net/minecraft/class_2596
      // 219: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 21c: aload 5
      // 21e: ifnonnull 290
      // 221: goto 231
      // 224: ldc2_w 5057429200472919784
      // 227: lload 3
      // 228: pop2
      // 229: pop2
      // 22a: checkcast net/minecraft/class_151
      // 22d: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 230: athrow
      // 231: ldc2_w 5055753100072700911
      // 234: lload 3
      // 235: pop2
      // 236: pop2
      // 237: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23a: ldc2_w 5053680946620472702
      // 23d: lload 3
      // 23e: pop2
      // 23f: pop2
      // 240: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 243: ldc2_w 5057025271642001180
      // 246: lload 3
      // 247: pop2
      // 248: pop2
      // 249: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 24c: new net/minecraft/class_2828$class_5911
      // 24f: dup
      // 250: bipush 4
      // 251: bipush 5
      // 252: ixor
      // 253: dup
      // 254: dup
      // 255: pop2
      // 256: ldc2_w 5055753100072700911
      // 259: lload 3
      // 25a: pop2
      // 25b: pop2
      // 25c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25f: ldc2_w 5053680946620472702
      // 262: lload 3
      // 263: pop2
      // 264: pop2
      // 265: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 268: ldc2_w 5053604577450158873
      // 26b: lload 3
      // 26c: pop2
      // 26d: pop2
      // 26e: getfield net/minecraft/class_1297.field_5976 Z
      // 271: invokespecial net/minecraft/class_2828$class_5911.<init> (ZZ)V
      // 274: ldc2_w 5056493575867215669
      // 277: lload 3
      // 278: pop2
      // 279: pop2
      // 27a: checkcast net/minecraft/class_2596
      // 27d: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 280: goto 290
      // 283: ldc2_w 5057429200472919784
      // 286: lload 3
      // 287: pop2
      // 288: pop2
      // 289: checkcast net/minecraft/class_151
      // 28c: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28f: athrow
      // 290: iinc 9 1
      // 293: iload 9
      // 295: goto 190
      // 298: aload 0
      // 299: dup
      // 29a: ldc2_w 5056578891852007326
      // 29d: lload 3
      // 29e: pop2
      // 29f: pop2
      // 2a0: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 2a3: aload 0
      // 2a4: ldc2_w 5057068241321300320
      // 2a7: lload 3
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 2ad: dload 1
      // 2ae: dadd
      // 2af: aload 0
      // 2b0: ldc2_w 5055678323030991248
      // 2b3: lload 3
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 2b9: ldc2_w 5053806141426346576
      // 2bc: lload 3
      // 2bd: pop2
      // 2be: pop2
      // 2bf: invokevirtual net/minecraft/class_1297.method_5814 (DDD)V
      // 2c2: aload 5
      // 2c4: ifnull 342
      // 2c7: iload 7
      // 2c9: goto 2d9
      // 2cc: ldc2_w 5057429200472919784
      // 2cf: lload 3
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: checkcast net/minecraft/class_151
      // 2d5: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d8: athrow
      // 2d9: ifeq 347
      // 2dc: ldc2_w 5055753100072700911
      // 2df: lload 3
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e5: ldc2_w 5053680946620472702
      // 2e8: lload 3
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ee: ldc2_w 5057025271642001180
      // 2f1: lload 3
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2f7: new net/minecraft/class_2833
      // 2fa: dup
      // 2fb: aload 0
      // 2fc: ldc2_w 5054158764348801353
      // 2ff: lload 3
      // 300: pop2
      // 301: pop2
      // 302: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 305: aload 0
      // 306: ldc2_w 5057506460169375772
      // 309: lload 3
      // 30a: pop2
      // 30b: pop2
      // 30c: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 30f: aload 0
      // 310: ldc2_w 5057146762664530062
      // 313: lload 3
      // 314: pop2
      // 315: pop2
      // 316: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 319: aload 0
      // 31a: ldc2_w 5056891319930730849
      // 31d: lload 3
      // 31e: pop2
      // 31f: pop2
      // 320: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 323: invokespecial net/minecraft/class_2833.<init> (Lnet/minecraft/class_243;FFZ)V
      // 326: ldc2_w 5056493575867215669
      // 329: lload 3
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_2596
      // 32f: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 332: goto 342
      // 335: ldc2_w 5057429200472919784
      // 338: lload 3
      // 339: pop2
      // 33a: pop2
      // 33b: checkcast net/minecraft/class_151
      // 33e: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 341: athrow
      // 342: aload 5
      // 344: ifnonnull 3c4
      // 347: ldc2_w 5055753100072700911
      // 34a: lload 3
      // 34b: pop2
      // 34c: pop2
      // 34d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 350: ldc2_w 5053680946620472702
      // 353: lload 3
      // 354: pop2
      // 355: pop2
      // 356: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 359: ldc2_w 5057025271642001180
      // 35c: lload 3
      // 35d: pop2
      // 35e: pop2
      // 35f: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 362: new net/minecraft/class_2828$class_2829
      // 365: dup
      // 366: aload 0
      // 367: ldc2_w 5056578891852007326
      // 36a: lload 3
      // 36b: pop2
      // 36c: pop2
      // 36d: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 370: aload 0
      // 371: ldc2_w 5057068241321300320
      // 374: lload 3
      // 375: pop2
      // 376: pop2
      // 377: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 37a: aload 0
      // 37b: ldc2_w 5055678323030991248
      // 37e: lload 3
      // 37f: pop2
      // 380: pop2
      // 381: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 384: bipush 2
      // 385: bipush 3
      // 386: ixor
      // 387: dup
      // 388: dup
      // 389: pop2
      // 38a: ldc2_w 5055753100072700911
      // 38d: lload 3
      // 38e: pop2
      // 38f: pop2
      // 390: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 393: ldc2_w 5053680946620472702
      // 396: lload 3
      // 397: pop2
      // 398: pop2
      // 399: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 39c: ldc2_w 5053604577450158873
      // 39f: lload 3
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: getfield net/minecraft/class_1297.field_5976 Z
      // 3a5: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 3a8: ldc2_w 5056493575867215669
      // 3ab: lload 3
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: checkcast net/minecraft/class_2596
      // 3b1: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 3b4: goto 3c4
      // 3b7: ldc2_w 5057429200472919784
      // 3ba: lload 3
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: checkcast net/minecraft/class_151
      // 3c0: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c3: athrow
      // 3c4: sipush 29922
      // 3c7: ldc2_w 2231148794997665535
      // 3ca: lload 3
      // 3cb: lxor
      // 3cc: pop2
      // 3cd: pop
      // 3ce: ldc "<enc:2211432e>"
      // 3d0: ldc2_w 5057192664028505860
      // 3d3: lload 3
      // 3d4: pop2
      // 3d5: pop2
      // 3d6: checkcast java/lang/String
      // 3d9: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 3dc: bipush 4
      // 3dd: bipush 5
      // 3de: ixor
      // 3df: dup
      // 3e0: dup
      // 3e1: pop2
      // 3e2: anewarray 252
      // 3e5: bipush 1
      // 3e6: dup
      // 3e7: pop2
      // 3e8: dup
      // 3e9: bipush 3
      // 3ea: bipush 4
      // 3eb: iand
      // 3ec: bipush 1
      // 3ed: dup
      // 3ee: pop2
      // 3ef: dload 1
      // 3f0: ldc2_w 5054041163577285944
      // 3f3: lload 3
      // 3f4: pop2
      // 3f5: pop2
      // 3f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f9: aastore
      // 3fa: ldc2_w 5055641496673587787
      // 3fd: lload 3
      // 3fe: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_556FD2.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: ldc2_w 5056644904108201364
      // 406: lload 3
      // 407: pop2
      // 408: pop2
      // 409: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 40c: ifeq 42e
      // 40f: ldc_w "nvRnBc"
      // 412: ldc2_w 5056943971017594675
      // 415: lload 3
      // 416: pop2
      // 417: pop2
      // 418: checkcast java/lang/String
      // 41b: invokestatic org/rusherhack/client/impl/C_AF7537.Ǉ (Ljava/lang/String;)V
      // 41e: goto 42e
      // 421: ldc2_w 5057429200472919784
      // 424: lload 3
      // 425: pop2
      // 426: pop2
      // 427: checkcast net/minecraft/class_151
      // 42a: invokestatic org/rusherhack/client/impl/C_556FD2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42d: athrow
      // 42e: areturn
   }

   static {
      d();
      long var11 = b ^ 62734015335163L;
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
      String var17 = "u\u0005\u008bYSc\u008ftõ\u001d\u0003\rm¼\u0092\u008a³\u0098¥ÁÐ\u0000\r\u0003\u001cÞ\u00ad8O \u0019é\u0088ñÈ Qû\u0085\u0087Ý\tNÍUiÂ\u0098óµ\u0011¯ÈôôóÜÙ2.\u009e®ì\u0084\u0000§Ç\u0080\u008f  7\u0010H.5\u0001á¬·Gù?«5¢Þ²Ã(°¿±\u009b\u0013Ê\t´Ò\u0012À²¤\u0004\u008b¯¶\u0014È/½× \u0095)õ\u0088\u0001A \u008dÉ#FåçóÐ\u0013P &X\u00adO }\u0098\féöG\nê\fM\u0010\u009fh\u0082\u0086Ð\u0010\u0016÷\u0091µT%ï\u0096.X «d%\u001d\u0090\u007f2æ$G/îàR¤tgå4\u009bh\u0003è¼\"\u0096ò\u0094B8\u0098¿";
      int var19 = "u\u0005\u008bYSc\u008ftõ\u001d\u0003\rm¼\u0092\u008a³\u0098¥ÁÐ\u0000\r\u0003\u001cÞ\u00ad8O \u0019é\u0088ñÈ Qû\u0085\u0087Ý\tNÍUiÂ\u0098óµ\u0011¯ÈôôóÜÙ2.\u009e®ì\u0084\u0000§Ç\u0080\u008f  7\u0010H.5\u0001á¬·Gù?«5¢Þ²Ã(°¿±\u009b\u0013Ê\t´Ò\u0012À²¤\u0004\u008b¯¶\u0014È/½× \u0095)õ\u0088\u0001A \u008dÉ#FåçóÐ\u0013P &X\u00adO }\u0098\féöG\nê\fM\u0010\u009fh\u0082\u0086Ð\u0010\u0016÷\u0091µT%ï\u0096.X «d%\u001d\u0090\u007f2æ$G/îàR¤tgå4\u009bh\u0003è¼\"\u0096ò\u0094B8\u0098¿"
         .length();
      char var16 = 'H';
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
                     String var4 = "hú½ÁãØlô%8\u0098Öö\u00932K";
                     int var5 = "hú½ÁãØlô%8\u0098Öö\u00932K".length();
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

                  var17 = "Ü\u000e4\u009d\u009aèR\u001fþñá¦\u001b+àý\u0014D\u001aä\u0006m×9Õ¦\u0004\u0085\u0014\u0015\u0098Î8\u0007Ó\f9\"g¦Úó\u001e\u000bhT\u0094ìØýçG=\u008b,\u008b©\u0094Ê\"\\Û\f²è\u000eGÇ\u0097\u0011]Øc'\u0095 É1\u001c¸z*\t[P\u0084É/1";
                  var19 = "Ü\u000e4\u009d\u009aèR\u001fþñá¦\u001b+àý\u0014D\u001aä\u0006m×9Õ¦\u0004\u0085\u0014\u0015\u0098Î8\u0007Ó\f9\"g¦Úó\u001e\u000bhT\u0094ìØýçG=\u008b,\u008b©\u0094Ê\"\\Û\f²è\u000eGÇ\u0097\u0011]Øc'\u0095 É1\u001c¸z*\t[P\u0084É/1"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23614;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_556FD2", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_556FD2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23760;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_556FD2", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_556FD2" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 51;
               case 1 -> 56;
               case 2 -> 34;
               case 3 -> 18;
               case 4 -> 30;
               case 5 -> 47;
               case 6 -> 38;
               case 7 -> 2;
               case 8 -> 29;
               case 9 -> 54;
               case 10 -> 12;
               case 11 -> 33;
               case 12 -> 41;
               case 13 -> 31;
               case 14 -> 45;
               case 15 -> 13;
               case 16 -> 28;
               case 17 -> 24;
               case 18 -> 57;
               case 19 -> 23;
               case 20 -> 21;
               case 21 -> 3;
               case 22 -> 46;
               case 23 -> 0;
               case 24 -> 14;
               case 25 -> 25;
               case 26 -> 15;
               case 27 -> 48;
               case 28 -> 39;
               case 29 -> 1;
               case 30 -> 32;
               case 31 -> 52;
               case 32 -> 16;
               case 33 -> 60;
               case 34 -> 36;
               case 35 -> 8;
               case 36 -> 17;
               case 37 -> 11;
               case 38 -> 59;
               case 39 -> 20;
               case 40 -> 10;
               case 41 -> 27;
               case 42 -> 44;
               case 43 -> 63;
               case 44 -> 58;
               case 45 -> 7;
               case 46 -> 53;
               case 47 -> 6;
               case 48 -> 43;
               case 49 -> 19;
               case 50 -> 55;
               case 51 -> 37;
               case 52 -> 62;
               case 53 -> 49;
               case 54 -> 40;
               case 55 -> 4;
               case 56 -> 26;
               case 57 -> 42;
               case 58 -> 5;
               case 59 -> 9;
               case 60 -> 35;
               case 61 -> 61;
               case 62 -> 22;
               default -> 50;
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
      k[0] = "$}/\u001e*o$}8B&`>68\\&u9Gl\u0004q";
      k[1] = "kbS/PokbDs\\`q)Dm\\uvX\u00163\u00041";
      k[2] = "\\\r=L\u001b W\u0002,\u0003q#C\u000e'H";
      k[3] = double.class;
      l[3] = "java/lang/Double";
      k[4] = "\u0015\u0013\u001dVM'\u0015\u0013\n\nA(\u000fX\n\u0014A=\b)[L\u0013";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "E6i e\rE6~|i\u0002_}~bi\u0017X\f.?8";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "c1\"\bdJh>3G\u0007G}8";
      k[9] = "\u001b 8YGD\u0007::\u0005]P\u00179q\u0014YX\u0011<+YTA\u001d|*\u0003\\]\u0007|0\u0015_T\u0017&,Ye]\u0015+:\u0005xT\u0007!>\u0010P";
      k[10] = "\f6si'*\u00079b&Z2\u0014>ko";
      k[11] = ",iAN\u0007t,iV\u0012\u000b{6\"V\f\u000bn1S\u0003SR";
      k[12] = "\t\t\u0017\u0014\bB\u0015\u0013\u0015H\u0012V\u0005\u0010^Y\u0016^\u0003\u0015\u0004\u0014\u0013Z\u0016\u0017^Ă";
      k[13] = "rT/c\u000ejrT8?\u0002eh\u001f8!\u0002ponm~W";
      k[14] = "bH}!)EbHj}%Jx\u0003jc%_\u007fr;:}\u001a";
      k[15] = ",#3\u0017h5091Kr! :zZu2&\u007f'\\n4*?3\u0017I%7%=W}";
      k[16] = ":H\u0004\u0018\u0005\u0003&R\u0006D\u001f\u00176QMU\u001b\u001f0T\u0017\u0018\u001e\u001b%VM˒";
      k[17] = "\b\u001epIHP\b\u001eg\u0015D_\u0012Ug\u000bDJ\u0015$5R\u0014";
      k[18] = float.class;
      l[18] = "java/lang/Float";
      k[19] = "\u001f:f\u001bR\u0012\u0003 dGH\u0006\u0013#/VL\u000e\u0015&u\u001bI\n\u0000$/ŉ";
      k[20] = "Mt\u001a\u0014@n8T\u0011\u001bQ!YZ\u001a\u0010U{-";
      k[21] = "/<xl[23&z0A&#%1!E.% klH7)`X.F%!\"l";
      k[22] = "\u001b@\u000bza2\u0007Z\t&{&\u0017YB7|5\u0011\u001c\u000f;~*\u0015\\\bzR%\u0007F\u001e5p37]\u00019r)\u0010";
      k[23] = "$[\u0017JR|Q{\u001cEC3,c\u000fBJzD";
      k[24] = "p##>\u0007U{,2qf[p'6+";
      k[25] = "p<\u007f\u0002\n\u0014q;5i\u0003\u001a5>\"\u00051Jycyi_\u001dyg4V\b\u000f/'E";
      k[26] = "A\u0004bA1\u001b\tCkU\t\u001e\u0012Y'TN\u000e{\u0007:Dn\u0018\u0012L$\u0004t`A\u0004bA1\u001b\tCkU\t";
      k[27] = "X\u0014X-\u0010p\u000f\u0006\u000ema*\f\u0002\bs\r\u0018^EQ$POZFS-\u0003p\u001f\u001b\u0012ta";
      k[28] = "A\u001bBR_v@\u001c\b9]t\u0015\u001d\u0014n\u000e$GGx\u0005\u000bwD\u0018@\u0000W{B";
      k[29] = "\u001cf\u001a\u00014H\u001bn\u0019C\nAAh\u001dU]\u0016\u001f?E93M\u001an\u0015Z2JP";
      k[30] = "i\u000e%&)Z>\u001csfX\u0000=\u0018ux42mT,#X_0\u0019rg1\u0014.Yh\u001fb\u0005-\u0003mv)\u001bm\u0019\u0015%8\u00187\u001c|n&X-d(rbY-\u0018om9\u0007P";
      k[31] = "a\u0014ok\u0015[9\u0015-5{\t6\tP`\u001b\u001d;\n9+\u0005]!rj:\u0006\u0007$\u001b!$F\u001d\\";
      k[32] = "\u001c\u001f\u0015;--\u001a\u001fF5R=\"A\u001a2mq@CA'>\u0011\u001d@Ah2s\u001f\u001bT;R";
      k[33] = "\u0019+*c\u001d3\u001e#)!#:D%-7tm\u001bxv[\u001c3Wv($RlK+";
      k[34] = "Z\u0019\\\u001f:>\r\u000b\n_Kd\u000e\u000f\fA'VYO\\\u001c{\u0001_K\u000e\u001a*9Z\u0017\u0002\u001cK";
      k[35] = "\u001d\b#\\$\"QMtO\u0015ǖ-I{[*yOK Ny\u0019\u0010\u001b\u007f\u0002heW\u0004$\\\u0015";
      k[36] = "\u0012\u0005\u0001\u001cJv^@V\u000f{˂\"DY\u001bD-@F\u0002\u000e\u0017M";
      k[37] = "N\u001e)~_]\u0011O(2#\u0004\u0012\u000b+%O6BMtr\u001ca\u0016H\"}O\u001f\u0016\t,8#\\\u0012Mw?_\u001b\r\u0016)B";
      k[38] = "!\u001c\u001f\u0002\u0011\u0017v\u000eIB`Mu\nO\\\f\u007f\"M\u0014\u0002_(\"\u0016R\\\u0018Ai\b\u0012F`";
      k[39] = "u\u001c7}#vx\u0000=;\u0019Ԓ\u001cZug%r$_)k#\u0013";
      k[40] = "{L\u0019\u0012}\b#M[L\u0013X+KB#)S;M^JbM{W&\u0019sN!RORm\u000e;*";
      k[41] = "^}\u0018yn>Lb\u0013z\u0010o\\t+fqoKu\u0019\u0002\u007fm\u0000~Yb|:@jb?}<\fe\u001exbgR\u0018";
      k[42] = "_,3+j}^|$6Zo5*03(f\u0004;0q'\u0006_28;:7N2z4Z";
      k[43] = "\u0003[f;^\u0003TI0{/YWM6eCk\u0001\u000fj?\u0013<V\f1lHF\u0006P/i/";
      k[44] = "X\u001f)pt\\Y\u0018c\u001bv^\f\u0019\u007fL#\u000e]A\u0013*q]]\u0001/u \\\u0011";
      k[45] = "\u001dk\u0007ol\u001bJyQ/\u001dAI}W1qs\u001e:\fo-$\u001eaJ1eMU\u007f\n+\u001d";
      k[46] = "('Lz\u0017[\u007f5\u001a:f\u0001|1\u001c$\n3*s@~[d}p\u001b-\u0001\u001e-,\u0005(f";
      k[47] = "G.6>3\u0001[!v,\rŅ+|4*2\fI~o?al\u0014}opm\u000e\u0016&z#\r";
      k[48] = " TZ\u0018n&\"\u000fOK\u000e*x\u0010ZNrD TZ\u0018n&\"\u000fOK\u000e)v\u0014DBo;n\u000e\u0000'1zzU_E3!o\u0006?";
      k[49] = "ww\u001e-5\u0005 eHmD_#aNs(mt&\u0015.}:t}Ss<S?c\u0013iD";
      k[50] = "R\u001b)fi\nEX$$\u0002TTft~a\t\u0001\u0001svbK";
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
               var12 = n(1725949760447318L, 0L);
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
               var23 = n(1725949760447318L, 0L);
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
               var23 = n(1725949760447318L, 0L);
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
         if (var8 != 253 && var8 != 241 && var8 != 'v' && var8 != 165) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_556FD2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
