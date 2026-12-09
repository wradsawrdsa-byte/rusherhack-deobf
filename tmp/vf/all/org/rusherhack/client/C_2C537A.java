package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_2C537A implements Globals {
   private static final long a = C_D10D50.a(-8071049016256669147L, 6772501470932695199L, MethodHandles.lookup().lookupClass()).a(188579451214939L);
   private static final Object[] b = new Object[51];
   private static final String[] c = new String[51];

   public static class_243 Ʊ(class_243 param0, class_243 param1, class_1309 param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_2C537A.a J
      // 003: ldc2_w 120884469213414
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -6912386727711072460
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/C_B160FD.Ũ ()I
      // 013: istore 6
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: iload 6
      // 01a: ifeq 073
      // 01d: astore 1
      // 01e: iload 3
      // 01f: bipush 5
      // 020: bipush 2
      // 021: ishr
      // 022: dup
      // 023: dup
      // 024: pop2
      // 025: if_icmplt 061
      // 028: aload 0
      // 029: ldc2_w -6908888923418780157
      // 02c: lload 4
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_243.method_1027 ()D
      // 033: ldc2_w 1.0E-5
      // 036: iload 6
      // 038: ifeq 0a4
      // 03b: goto 04c
      // 03e: ldc2_w -6912815147619864099
      // 041: lload 4
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: dcmpg
      // 04d: ifge 074
      // 050: goto 061
      // 053: ldc2_w -6912815147619864099
      // 056: lload 4
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: aload 1
      // 062: goto 073
      // 065: ldc2_w -6912815147619864099
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: areturn
      // 074: aload 0
      // 075: ldc2_w -6912528295255267305
      // 078: lload 4
      // 07a: pop2
      // 07b: pop2
      // 07c: getfield net/minecraft/class_243.field_1352 D
      // 07f: aload 0
      // 080: ldc2_w -6912528295255267305
      // 083: lload 4
      // 085: pop2
      // 086: pop2
      // 087: getfield net/minecraft/class_243.field_1352 D
      // 08a: dmul
      // 08b: aload 0
      // 08c: ldc2_w -6912038314741708242
      // 08f: lload 4
      // 091: pop2
      // 092: pop2
      // 093: getfield net/minecraft/class_243.field_1350 D
      // 096: aload 0
      // 097: ldc2_w -6912038314741708242
      // 09a: lload 4
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield net/minecraft/class_243.field_1350 D
      // 0a1: dmul
      // 0a2: dadd
      // 0a3: dup2
      // 0a4: dstore 7
      // 0a6: ldc2_w 0.001
      // 0a9: dcmpl
      // 0aa: iload 6
      // 0ac: ifeq 0db
      // 0af: ifle 0da
      // 0b2: goto 0c3
      // 0b5: ldc2_w -6912815147619864099
      // 0b8: lload 4
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: bipush 2
      // 0c4: bipush 3
      // 0c5: ixor
      // 0c6: dup
      // 0c7: dup
      // 0c8: pop2
      // 0c9: goto 0de
      // 0cc: ldc2_w -6912815147619864099
      // 0cf: lload 4
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: bipush 0
      // 0db: bipush 1
      // 0dc: dup
      // 0dd: pop2
      // 0de: istore 9
      // 0e0: dconst_0
      // 0e1: dstore 10
      // 0e3: dconst_0
      // 0e4: dstore 12
      // 0e6: iload 9
      // 0e8: ifeq 119
      // 0eb: dload 7
      // 0ed: ldc2_w -6912988032758816436
      // 0f0: lload 4
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokestatic java/lang/Math.sqrt (D)D
      // 0f7: dstore 14
      // 0f9: aload 0
      // 0fa: dup
      // 0fb: ldc2_w -6912528295255267305
      // 0fe: lload 4
      // 100: pop2
      // 101: pop2
      // 102: getfield net/minecraft/class_243.field_1352 D
      // 105: dload 14
      // 107: ddiv
      // 108: dstore 10
      // 10a: ldc2_w -6912038314741708242
      // 10d: lload 4
      // 10f: pop2
      // 110: pop2
      // 111: getfield net/minecraft/class_243.field_1350 D
      // 114: dload 14
      // 116: ddiv
      // 117: dstore 12
      // 119: aload 2
      // 11a: ldc2_w -6909441350451630213
      // 11d: lload 4
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 124: dup
      // 125: astore 14
      // 127: aload 1
      // 128: aload 2
      // 129: ldc2_w -6912766558149914238
      // 12c: lload 4
      // 12e: pop2
      // 12f: pop2
      // 130: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 133: ldc2_w -6912435232957511501
      // 136: lload 4
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_243
      // 13d: invokevirtual net/minecraft/class_243.method_1020 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 140: ldc2_w -6909416633277426986
      // 143: lload 4
      // 145: pop2
      // 146: pop2
      // 147: checkcast net/minecraft/class_243
      // 14a: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 14d: astore 15
      // 14f: aload 1
      // 150: astore 16
      // 152: aload 0
      // 153: astore 0
      // 154: bipush 0
      // 155: bipush 1
      // 156: dup
      // 157: pop2
      // 158: istore 17
      // 15a: iload 17
      // 15c: iload 3
      // 15d: if_icmpge 4de
      // 160: aload 0
      // 161: iload 6
      // 163: ifeq 4f0
      // 166: iload 6
      // 168: ifeq 1d4
      // 16b: goto 17c
      // 16e: ldc2_w -6912815147619864099
      // 171: lload 4
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_151
      // 178: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17b: athrow
      // 17c: ldc2_w -6908888923418780157
      // 17f: lload 4
      // 181: pop2
      // 182: pop2
      // 183: invokevirtual net/minecraft/class_243.method_1027 ()D
      // 186: ldc2_w 1.0E-5
      // 189: dcmpg
      // 18a: ifge 1b0
      // 18d: goto 19e
      // 190: ldc2_w -6912815147619864099
      // 193: lload 4
      // 195: pop2
      // 196: pop2
      // 197: checkcast net/minecraft/class_151
      // 19a: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19d: athrow
      // 19e: aload 2
      // 19f: goto 4df
      // 1a2: ldc2_w -6912815147619864099
      // 1a5: lload 4
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast net/minecraft/class_151
      // 1ac: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1af: athrow
      // 1b0: aload 2
      // 1b1: dup
      // 1b2: aload 15
      // 1b4: ldc2_w -6912057139020486473
      // 1b7: lload 4
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast net/minecraft/class_238
      // 1be: invokevirtual net/minecraft/class_1297.method_5857 (Lnet/minecraft/class_238;)V
      // 1c1: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 1c4: aload 0
      // 1c5: ldc2_w -6909099334656636153
      // 1c8: lload 4
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast net/minecraft/class_243
      // 1cf: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.callCollide (Lnet/minecraft/class_243;)Lnet/minecraft/class_243; 2
      // 1d4: astore 18
      // 1d6: aload 16
      // 1d8: aload 18
      // 1da: ldc2_w -6910998630159940919
      // 1dd: lload 4
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast net/minecraft/class_243
      // 1e4: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 1e7: astore 16
      // 1e9: aload 15
      // 1eb: aload 18
      // 1ed: ldc2_w -6909416633277426986
      // 1f0: lload 4
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast net/minecraft/class_243
      // 1f7: invokevirtual net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 1fa: astore 15
      // 1fc: aload 18
      // 1fe: ldc2_w -6912147576525358191
      // 201: lload 4
      // 203: pop2
      // 204: pop2
      // 205: getfield net/minecraft/class_243.field_1351 D
      // 208: aload 0
      // 209: ldc2_w -6912147576525358191
      // 20c: lload 4
      // 20e: pop2
      // 20f: pop2
      // 210: getfield net/minecraft/class_243.field_1351 D
      // 213: dcmpl
      // 214: iload 6
      // 216: ifeq 27c
      // 219: ifeq 27b
      // 21c: goto 22d
      // 21f: ldc2_w -6912815147619864099
      // 222: lload 4
      // 224: pop2
      // 225: pop2
      // 226: checkcast net/minecraft/class_151
      // 229: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22c: athrow
      // 22d: aload 0
      // 22e: ldc2_w -6912147576525358191
      // 231: lload 4
      // 233: pop2
      // 234: pop2
      // 235: getfield net/minecraft/class_243.field_1351 D
      // 238: dconst_0
      // 239: dcmpg
      // 23a: iload 6
      // 23c: ifeq 27c
      // 23f: goto 250
      // 242: ldc2_w -6912815147619864099
      // 245: lload 4
      // 247: pop2
      // 248: pop2
      // 249: checkcast net/minecraft/class_151
      // 24c: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24f: athrow
      // 250: ifge 27b
      // 253: goto 264
      // 256: ldc2_w -6912815147619864099
      // 259: lload 4
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast net/minecraft/class_151
      // 260: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 263: athrow
      // 264: bipush 5
      // 265: bipush 2
      // 266: ishr
      // 267: dup
      // 268: dup
      // 269: pop2
      // 26a: goto 27f
      // 26d: ldc2_w -6912815147619864099
      // 270: lload 4
      // 272: pop2
      // 273: pop2
      // 274: checkcast net/minecraft/class_151
      // 277: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27a: athrow
      // 27b: bipush 0
      // 27c: bipush 1
      // 27d: dup
      // 27e: pop2
      // 27f: istore 19
      // 281: aload 16
      // 283: ldc2_w -6912528295255267305
      // 286: lload 4
      // 288: pop2
      // 289: pop2
      // 28a: getfield net/minecraft/class_243.field_1352 D
      // 28d: aload 15
      // 28f: ldc2_w -6912213622631853625
      // 292: lload 4
      // 294: pop2
      // 295: pop2
      // 296: getfield net/minecraft/class_238.field_1322 D
      // 299: aload 16
      // 29b: ldc2_w -6912038314741708242
      // 29e: lload 4
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: getfield net/minecraft/class_243.field_1350 D
      // 2a5: ldc2_w -6912640520009328495
      // 2a8: lload 4
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: invokestatic net/minecraft/class_2338.method_49637 (DDD)Lnet/minecraft/class_2338;
      // 2af: dup
      // 2b0: astore 20
      // 2b2: aload 18
      // 2b4: dup
      // 2b5: dup_x1
      // 2b6: ldc2_w -6912528295255267305
      // 2b9: lload 4
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: getfield net/minecraft/class_243.field_1352 D
      // 2c0: dstore 7
      // 2c2: ldc2_w -6912147576525358191
      // 2c5: lload 4
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: getfield net/minecraft/class_243.field_1351 D
      // 2cc: dstore 21
      // 2ce: ldc2_w -6912038314741708242
      // 2d1: lload 4
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: getfield net/minecraft/class_243.field_1350 D
      // 2d8: dstore 23
      // 2da: ldc2_w -6910949085825179185
      // 2dd: lload 4
      // 2df: pop2
      // 2e0: pop2
      // 2e1: checkcast net/minecraft/class_2338
      // 2e4: invokestatic org/rusherhack/client/C_38E9C6.Ɛ (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 2e7: ldc2_w -6909527030577679938
      // 2ea: lload 4
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: getstatic net/minecraft/class_2246.field_10343 Lnet/minecraft/class_2248;
      // 2f1: ldc2_w -6911932346482030455
      // 2f4: lload 4
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: checkcast net/minecraft/class_2248
      // 2fb: invokevirtual net/minecraft/class_4970$class_4971.method_27852 (Lnet/minecraft/class_2248;)Z
      // 2fe: iload 6
      // 300: ifeq 36a
      // 303: ifeq 33d
      // 306: goto 317
      // 309: ldc2_w -6912815147619864099
      // 30c: lload 4
      // 30e: pop2
      // 30f: pop2
      // 310: checkcast net/minecraft/class_151
      // 313: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 316: athrow
      // 317: dload 7
      // 319: ldc2_w 0.25
      // 31c: dmul
      // 31d: dstore 7
      // 31f: dload 21
      // 321: ldc2_w 0.05
      // 324: dmul
      // 325: dstore 21
      // 327: dload 23
      // 329: ldc2_w 0.25
      // 32c: dmul
      // 32d: dstore 23
      // 32f: dconst_1
      // 330: dstore 27
      // 332: dconst_0
      // 333: dstore 29
      // 335: dconst_1
      // 336: dstore 25
      // 338: dload 21
      // 33a: goto 3f9
      // 33d: ldc2_w -6910816393948346980
      // 340: lload 4
      // 342: pop2
      // 343: pop2
      // 344: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 347: ldc2_w -6909607092740046724
      // 34a: lload 4
      // 34c: pop2
      // 34d: pop2
      // 34e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 351: aload 20
      // 353: ldc2_w -6909272578683590999
      // 356: lload 4
      // 358: pop2
      // 359: pop2
      // 35a: checkcast net/minecraft/class_2338
      // 35d: invokevirtual net/minecraft/class_1937.method_8316 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3610;
      // 360: ldc2_w -6912548221023149613
      // 363: lload 4
      // 365: pop2
      // 366: pop2
      // 367: invokevirtual net/minecraft/class_3610.method_15769 ()Z
      // 36a: ifne 381
      // 36d: ldc2_w 0.8
      // 370: dstore 25
      // 372: ldc2_w 0.8
      // 375: dstore 27
      // 377: ldc2_w 0.02
      // 37a: dstore 29
      // 37c: dload 21
      // 37e: goto 3f9
      // 381: ldc2_w 0.98
      // 384: dstore 27
      // 386: ldc2_w 0.08
      // 389: dstore 29
      // 38b: iload 19
      // 38d: ifeq 3f2
      // 390: aload 16
      // 392: ldc2_w -6912528295255267305
      // 395: lload 4
      // 397: pop2
      // 398: pop2
      // 399: getfield net/minecraft/class_243.field_1352 D
      // 39c: aload 15
      // 39e: ldc2_w -6912213622631853625
      // 3a1: lload 4
      // 3a3: pop2
      // 3a4: pop2
      // 3a5: getfield net/minecraft/class_238.field_1322 D
      // 3a8: ldc2_w 0.1
      // 3ab: dsub
      // 3ac: aload 16
      // 3ae: ldc2_w -6912038314741708242
      // 3b1: lload 4
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: getfield net/minecraft/class_243.field_1350 D
      // 3b8: ldc2_w -6912640520009328495
      // 3bb: lload 4
      // 3bd: pop2
      // 3be: pop2
      // 3bf: invokestatic net/minecraft/class_2338.method_49637 (DDD)Lnet/minecraft/class_2338;
      // 3c2: dup
      // 3c3: astore 31
      // 3c5: ldc2_w -6910949085825179185
      // 3c8: lload 4
      // 3ca: pop2
      // 3cb: pop2
      // 3cc: checkcast net/minecraft/class_2338
      // 3cf: invokestatic org/rusherhack/client/C_38E9C6.Ɛ (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 3d2: ldc2_w -6909342235189056782
      // 3d5: lload 4
      // 3d7: pop2
      // 3d8: pop2
      // 3d9: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 3dc: ldc2_w -6912906485917124981
      // 3df: lload 4
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: invokevirtual net/minecraft/class_2248.method_9499 ()F
      // 3e6: f2d
      // 3e7: ldc2_w 0.91
      // 3ea: dmul
      // 3eb: dstore 25
      // 3ed: dload 21
      // 3ef: goto 3f9
      // 3f2: ldc2_w 0.91
      // 3f5: dstore 25
      // 3f7: dload 21
      // 3f9: dload 29
      // 3fb: dsub
      // 3fc: dload 27
      // 3fe: dmul
      // 3ff: dstore 21
      // 401: dload 7
      // 403: dload 25
      // 405: dmul
      // 406: dstore 7
      // 408: dload 23
      // 40a: dload 25
      // 40c: dmul
      // 40d: dstore 23
      // 40f: iload 6
      // 411: ifeq 4d9
      // 414: iload 9
      // 416: ifeq 4c8
      // 419: goto 42a
      // 41c: ldc2_w -6912815147619864099
      // 41f: lload 4
      // 421: pop2
      // 422: pop2
      // 423: checkcast net/minecraft/class_151
      // 426: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 429: athrow
      // 42a: iload 19
      // 42c: ifeq 454
      // 42f: goto 440
      // 432: ldc2_w -6912815147619864099
      // 435: lload 4
      // 437: pop2
      // 438: pop2
      // 439: checkcast net/minecraft/class_151
      // 43c: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43f: athrow
      // 440: ldc2_w 0.1
      // 443: goto 457
      // 446: ldc2_w -6912815147619864099
      // 449: lload 4
      // 44b: pop2
      // 44c: pop2
      // 44d: checkcast net/minecraft/class_151
      // 450: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 453: athrow
      // 454: ldc2_w 0.02
      // 457: dstore 31
      // 459: dload 7
      // 45b: dload 10
      // 45d: dload 31
      // 45f: dmul
      // 460: dadd
      // 461: dstore 7
      // 463: dload 23
      // 465: dload 12
      // 467: dload 31
      // 469: dmul
      // 46a: dadd
      // 46b: iload 6
      // 46d: ifeq 48b
      // 470: dstore 23
      // 472: iload 19
      // 474: ifeq 48e
      // 477: ldc2_w 0.28
      // 47a: goto 48b
      // 47d: ldc2_w -6912815147619864099
      // 480: lload 4
      // 482: pop2
      // 483: pop2
      // 484: checkcast net/minecraft/class_151
      // 487: invokestatic org/rusherhack/client/C_2C537A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48a: athrow
      // 48b: goto 491
      // 48e: ldc2_w 0.25
      // 491: dstore 25
      // 493: iload 6
      // 495: ifeq 4d9
      // 498: dload 7
      // 49a: dup2
      // 49b: dmul
      // 49c: dload 23
      // 49e: dup2
      // 49f: dmul
      // 4a0: dadd
      // 4a1: ldc2_w -6912988032758816436
      // 4a4: lload 4
      // 4a6: pop2
      // 4a7: pop2
      // 4a8: invokestatic java/lang/Math.sqrt (D)D
      // 4ab: dup2
      // 4ac: dstore 27
      // 4ae: dload 25
      // 4b0: dcmpl
      // 4b1: ifle 4c8
      // 4b4: dload 7
      // 4b6: dload 27
      // 4b8: ddiv
      // 4b9: dload 25
      // 4bb: dmul
      // 4bc: dstore 7
      // 4be: dload 23
      // 4c0: dload 27
      // 4c2: ddiv
      // 4c3: dload 25
      // 4c5: dmul
      // 4c6: dstore 23
      // 4c8: new net/minecraft/class_243
      // 4cb: dup
      // 4cc: dload 7
      // 4ce: dload 21
      // 4d0: iinc 17 1
      // 4d3: dload 23
      // 4d5: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 4d8: astore 0
      // 4d9: iload 6
      // 4db: ifne 15a
      // 4de: aload 2
      // 4df: aload 14
      // 4e1: ldc2_w -6912057139020486473
      // 4e4: lload 4
      // 4e6: pop2
      // 4e7: pop2
      // 4e8: checkcast net/minecraft/class_238
      // 4eb: invokevirtual net/minecraft/class_1297.method_5857 (Lnet/minecraft/class_238;)V
      // 4ee: aload 16
      // 4f0: areturn
      // 4f1: astore 0
      // 4f2: aload 0
      // 4f3: aload 2
      // 4f4: aload 14
      // 4f6: ldc2_w -6912057139020486473
      // 4f9: lload 4
      // 4fb: pop2
      // 4fc: pop2
      // 4fd: checkcast net/minecraft/class_238
      // 500: invokevirtual net/minecraft/class_1297.method_5857 (Lnet/minecraft/class_238;)V
      // 503: athrow
   }

   public static class_243 ύ(class_243 var0, class_1309 var1, int var2) {
      long var3 = a ^ 94040056970515L;
      return a<"F">(var0, a<"Ö">(var1, -5339110202537436879L, var3), var1, var2, -5340076310173287356L, var3);
   }

   public static class_243 ɨ(class_1309 var0, int var1) {
      long var2 = a ^ 129887047102063L;
      return a<"F">(a<"Ö">(var0, -6441853218185849077L, var2), var0, var1, -6443370735065538877L, var2);
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 5;
               case 2 -> 49;
               case 3 -> 19;
               case 4 -> 35;
               case 5 -> 14;
               case 6 -> 23;
               case 7 -> 30;
               case 8 -> 48;
               case 9 -> 29;
               case 10 -> 42;
               case 11 -> 9;
               case 12 -> 22;
               case 13 -> 60;
               case 14 -> 56;
               case 15 -> 20;
               case 16 -> 47;
               case 17 -> 55;
               case 18 -> 34;
               case 19 -> 58;
               case 20 -> 10;
               case 21 -> 24;
               case 22 -> 13;
               case 23 -> 45;
               case 24 -> 43;
               case 25 -> 28;
               case 26 -> 16;
               case 27 -> 51;
               case 28 -> 26;
               case 29 -> 59;
               case 30 -> 8;
               case 31 -> 1;
               case 32 -> 38;
               case 33 -> 37;
               case 34 -> 15;
               case 35 -> 3;
               case 36 -> 4;
               case 37 -> 36;
               case 38 -> 33;
               case 39 -> 27;
               case 40 -> 11;
               case 41 -> 63;
               case 42 -> 6;
               case 43 -> 53;
               case 44 -> 18;
               case 45 -> 2;
               case 46 -> 12;
               case 47 -> 31;
               case 48 -> 44;
               case 49 -> 21;
               case 50 -> 41;
               case 51 -> 50;
               case 52 -> 46;
               case 53 -> 52;
               case 54 -> 25;
               case 55 -> 57;
               case 56 -> 62;
               case 57 -> 54;
               case 58 -> 17;
               case 59 -> 61;
               case 60 -> 32;
               case 61 -> 40;
               case 62 -> 0;
               default -> 39;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      b[0] = "\u0010fR/\u001e<\u0010fEs\u00123\n-Em\u0012&\r\\\u00172Cl";
      b[1] = "r\u0006u%-Vr\u0006by!YhMbg!Lo<3?s";
      b[2] = "\u001f#S4\u001dn\u00039Qh\u0007z\u0013:\u001ay\u0003r\u0015?@4ѹ";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = double.class;
      c[4] = "java/lang/Double";
      b[5] = "p0Q\u001bCFp0FGOIj{FYO\\m\n\u0013\u0006\u0016";
      b[6] = "O\u001f\u0016Y{AO\u001f\u0001\u0005wNUT\u0001\u001bw[R%PD%\u0010";
      b[7] = "\u001c\u0007]NI+\u001c\u0007J\u0012E$\u0006LJ\fE1\u0001=\u001aV\u0015r";
      b[8] = "\u0019Kr\u007f\u0016\b\u0019Ke#\u001a\u0007\u0003\u0000e=\u001a\u0012\u0004q4gCQ";
      b[9] = "\u0003$7\u001eWc\u0003$ B[l\u0019o \\[y\u001e\u001eq\u0002\u000e2";
      b[10] = "7c\u0007\u0014\u001c6+y\u0005H\u0006\";zNY\u0002*=\u007f\u0014\u0014\u000f31?\u0001Y\r&+b\u000fH\u001dm=\u007f\u0014S\u001a:vX-S\u0016*6T\u000eN\u00077!";
      b[11] = "v1$%FKv13yJDlz3gJQk\u000bb9\u001f\u0014";
      b[12] = "`(\u001ahyb`(\r4umzc\r*ux}\u0012]w$";
      b[13] = "%\u0013>\u0016Ds%\u0013)JH|?X)THi8)x\u000b\u0011";
      b[14] = void.class;
      c[14] = "java/lang/Void";
      b[15] = boolean.class;
      c[15] = "java/lang/Boolean";
      b[16] = "J;i=vmV!kalyF\" phq@'z=F";
      b[17] = float.class;
      c[17] = "java/lang/Float";
      b[18] = ";9Q6\u0002?06@ya2%0";
      b[19] = "Pt\u000e@69Pt\u0019\u001c:6J?\u0019\u0002:#MNK[j";
      b[20] = "\u001cj5<\u0012:\u0000p7`\b.\u0010s|q\f&\u0016v&<՞";
      b[21] = "seEg\u001c]o\u007fG;\u0006I\u007f|\f*\u0002AyyVg\u000fXu9e%\u0001J}{Q";
      b[22] = "k0ThL\\`?E'-Rk4A}";
      b[23] = "HZMx\u000b\u0016\u000eU\u0010 k\u0012\u001c\u0019\u0017&\u0007 H]M~kM\f\u0015\u00171\t\u000b\u0011^KA";
      b[24] = "onNC@)e-\u0010[qs9kJ_\u001dAd,\u0013\u0006q*0n\u0017CI-0([8Lw=q\u0012\b\fm$**";
      b[25] = "Ydfbw\u0012\u0002yf$\u001c\u0005\tgg;p7^%=d `Z+z1|\u0000]vf<\u001c";
      b[26] = "Z.\u001c\u000b\u0000\b^qVU=\u0018\fv\u0003%Z\u0017\u0001s\u000b\u0003=JZ(^\u000e\\\fUu\u0006n\u0004L_+\u0007\u000fBC\u0002sg";
      b[27] = "JEe]3]\u0019N6WAϧs\u001a5\u0006xB\u0012\\:[ \"O]uQ:[C]a<{Z\u0016\u001beC/CO\\\n\u0005~\u0018JCkCqE\u0012#";
      b[28] = "^\u0019\u0014'\u007fS\u0011\f\u00120\u0016F\u0000\nK-A\u0011Y\\\u0013z\u0016\u0016Q\u001aB!v\u0011\f\u0006O";
      b[29] = "6mOjdYed\u0016#\u000eKgn\u0014wY\u001c83O\u001b5\\bxA$?\u001f<`";
      b[30] = ">\u000f\u0017\"72m\u0018JpQ,b\u001eI*=\u001e>S\u0016Mhv5[I,.yh\u0003)|<w`\u0004R/+*2b";
      b[31] = "F\u000f%\u001c\u0003CJ\u000f1q\u001dW\u0006\u0011=\u001d/\u0007JKkqIWD\u001e<\n\u001a@\u0019LZ";
      b[32] = "\u001f:::\td\u0013:.W\u0017p_$\";% \u0013yzWCp\u001d+#,\u0010g@yEf\b$E'uhK\"JD";
      b[33] = "nuqo\u0014&(z,7t)6'/:#~lwrVN:'*;4\b'lv";
      b[34] = "6\u001et\u001d!ym\u0003t[Jnf\u001duD&\\1^%\u001ep\u000b5QhN*k2\ftCJbi\u0000mDtz4\u0006g#";
      b[35] = "lSM#+M*\\\u0010{KB4\u0001\u0013v\u001c\u0015nQO\u001aqQ%\f\u0007x7LnP";
      b[36] = "#O\u0017AESt[M\t}ŎI\u000fQ\\EA6[H\u0005\u0002.";
      b[37] = "\u0005pr _gC\u007f/x?cQ3(~SQ\u0005wr!??\u0003uqy^y\f()\u0019\u00069\u0006v(x@6[.H";
      b[38] = "4PSJ:>gG\u000e\u0018\\+dP\tI\u000b|>\u0007W%f8u]\u001dG %>\u0001";
      b[39] = "\u001d\u007fO\u0001*.\u0011\u007f[l4:]aW\u0000\u0006n\u0011>\u0001\\Qn\u001e;\t\f0(\u0011fQl";
      b[40] = "l\u0018\u001c\u001eF~k\u0018ZR=#=\u0000\u0005DQ\u0011lM[\u0018\u0002Fj\u0001\u0015CM$,\u001c^\u001f=|-\f\u0005S_:0GY#\u0007; \u001c\u0015AA&k@e\u001fY?m\u0007]\u0018Yy!|";
      b[41] = " `U\u0011\u001a\u0000sk\u0006\u001bhǆ\u0019?\u0005JQ\u001fxy\n\u0017\t\u007f 9\u0000I\b\u001ef6]\u0011hCgyW\u000b\u0011Ogm:J\u0010\u001a!iE\u001e\tCf\u0006\u0003ORFygE@\u000f\u001e\u0019";
      b[42] = ",O=x3>j@` S1t\u001dc-\u0004f.M=Ai\"e\u0010w#/?.L";
      b[43] = "H^,OZ\u0017\bD5\u0014bB\u0018C%N\u000epL\u0002z\u0017S'\u001c]$Q\u0005\u0019\u0004\u0000\"[b";
      b[44] = "x\u0006JK@c\u007f[VF f+JWALTw\n\u0006\u0017 i;\r\u000b\u001e]z<TW&";
      b[45] = "\u0010(a\u0000W_\u0000`b@hF\u0005jbyR@\fpn\u001b\u0014]G,\u001eC\u0015M\u001c`|\u0005\b\u0006@\u0010";
      b[46] = "&\u0003\u00008N\u0002*\u0003\u0014UP\u0016f\u001d\u00189bD!DOd5B%GF5T\u0004*\u001a\u001eU";
      b[47] = "LW]\u0011\u0015e\u001f\\\u000e\u001bgsu]X\u0002Z\u007f\r\t\r\u001d\u001e\u001a\u0019[@M\u0002bM\u000e_\tg";
      b[48] = "N\\\u0007q;BMW[oZƳ\"\u0012\u0006kgP\u001a\u0015\u0006-++\u001fQ\u0003,1YDL\u0003jZ";
      b[49] = "\u0001x XP,Gw}\u00000(U;z\u0006\\\u001a\u0001\u007f#P0t\u0007}#\u0001Q2\b {a\tr\u0002~z\u0000O}_&\u001a";
      b[50] = "\u0006YMtN\u0001\t\u0010Kp1\u0018\u0000!\u001fc\u000e\f\u0001]LjWE";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = f(1605412411601458L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1605412411601458L, 0L);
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
                     b[var4] = var19;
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
               var23 = f(1605412411601458L, 0L);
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
         if (var8 != 'Z' && var8 != 206 && var8 != 'C' && var8 != 213) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("org/rusherhack/client/C_2C537A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
