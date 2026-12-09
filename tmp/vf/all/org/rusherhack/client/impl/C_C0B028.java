package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.local.LocalAccess;

public final class C_C0B028 extends ʀ<Waypoint> {
   private static final long c = C_D10D50.a(8022923563654694724L, 6029703576603586890L, MethodHandles.lookup().lookupClass()).a(153573462894738L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[41];
   private static final String[] r = new String[41];

   public Waypoint Ͻ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C0B028.c J
      // 003: ldc2_w 17580231086745
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -1206795742710543079
      // 00e: lload 2
      // 00f: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 1
      // 015: ldc2_w -1206919586671715238
      // 018: lload 2
      // 019: invokedynamic È (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: dup
      // 01f: dup_x1
      // 020: dup2
      // 021: dup2
      // 022: sipush 24289
      // 025: ldc2_w 4181322874697211477
      // 028: lload 2
      // 029: lxor
      // 02a: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w -1203292377907043284
      // 032: lload 2
      // 033: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w -1206442451765886917
      // 03b: lload 2
      // 03c: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -1206302052422449485
      // 044: lload 2
      // 045: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: astore 1
      // 04b: sipush 8014
      // 04e: ldc2_w 5395712897349820409
      // 051: lload 2
      // 052: lxor
      // 053: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w -1206578346351384362
      // 05b: lload 2
      // 05c: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ldc2_w -1206442451765886917
      // 064: lload 2
      // 065: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w -1206302052422449485
      // 06d: lload 2
      // 06e: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: astore 14
      // 075: ldc "@"
      // 077: ldc2_w -1203292377907043284
      // 07a: lload 2
      // 07b: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -1206442451765886917
      // 083: lload 2
      // 084: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w -1206364746642158383
      // 08c: lload 2
      // 08d: invokedynamic È (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: dstore 6
      // 094: ldc "\u0010"
      // 096: ldc2_w -1206578346351384362
      // 099: lload 2
      // 09a: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w -1206442451765886917
      // 0a2: lload 2
      // 0a3: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -1206364746642158383
      // 0ab: lload 2
      // 0ac: invokedynamic È (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: dstore 8
      // 0b3: ldc "B"
      // 0b5: ldc2_w -1203292377907043284
      // 0b8: lload 2
      // 0b9: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w -1206442451765886917
      // 0c1: lload 2
      // 0c2: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w -1206364746642158383
      // 0ca: lload 2
      // 0cb: invokedynamic È (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: dstore 10
      // 0d2: sipush 14233
      // 0d5: ldc2_w 6311007854443968299
      // 0d8: lload 2
      // 0d9: lxor
      // 0da: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w -1206578346351384362
      // 0e2: lload 2
      // 0e3: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -1206442451765886917
      // 0eb: lload 2
      // 0ec: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w -1206302052422449485
      // 0f4: lload 2
      // 0f5: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w -1206531287119062235
      // 0fd: lload 2
      // 0fe: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: astore 12
      // 105: sipush 25391
      // 108: ldc2_w 5122739511550075802
      // 10b: lload 2
      // 10c: lxor
      // 10d: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w -1203292377907043284
      // 115: lload 2
      // 116: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w -1206442451765886917
      // 11e: lload 2
      // 11f: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -1202618556939014406
      // 127: lload 2
      // 128: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: istore 13
      // 12f: aconst_null
      // 130: astore 0
      // 131: astore 4
      // 133: aload 12
      // 135: sipush 21376
      // 138: ldc2_w 3276337003662758704
      // 13b: lload 2
      // 13c: lxor
      // 13d: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w -1206578346351384362
      // 145: lload 2
      // 146: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -1206728659917458721
      // 14e: lload 2
      // 14f: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 4
      // 156: ifnonnull 197
      // 159: ifeq 176
      // 15c: goto 169
      // 15f: ldc2_w -1202748437148413328
      // 162: lload 2
      // 163: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: ldc2_w -1202543167319472028
      // 16c: lload 2
      // 16d: invokedynamic Ì (JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: astore 0
      // 173: goto 1f4
      // 176: aload 12
      // 178: sipush 32694
      // 17b: ldc2_w 4591367970517909253
      // 17e: lload 2
      // 17f: lxor
      // 180: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w -1203292377907043284
      // 188: lload 2
      // 189: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ldc2_w -1206728659917458721
      // 191: lload 2
      // 192: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: aload 4
      // 199: ifnonnull 1da
      // 19c: ifeq 1b9
      // 19f: goto 1ac
      // 1a2: ldc2_w -1202748437148413328
      // 1a5: lload 2
      // 1a6: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: ldc2_w -1202499393026561032
      // 1af: lload 2
      // 1b0: invokedynamic Ì (JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: astore 0
      // 1b6: goto 1f4
      // 1b9: aload 12
      // 1bb: sipush 5189
      // 1be: ldc2_w 7257909013673252083
      // 1c1: lload 2
      // 1c2: lxor
      // 1c3: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc2_w -1206578346351384362
      // 1cb: lload 2
      // 1cc: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -1206728659917458721
      // 1d4: lload 2
      // 1d5: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: ifeq 1ea
      // 1dd: ldc2_w -1205854106268504966
      // 1e0: lload 2
      // 1e1: invokedynamic Ì (JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: astore 0
      // 1e7: goto 1f4
      // 1ea: ldc2_w -1202543167319472028
      // 1ed: lload 2
      // 1ee: invokedynamic Ì (JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: astore 0
      // 1f4: new org/rusherhack/client/api/system/waypoint/Waypoint
      // 1f7: dup
      // 1f8: aload 1
      // 1f9: new net/minecraft/class_243
      // 1fc: aload 14
      // 1fe: dup_x1
      // 1ff: dup
      // 200: pop2
      // 201: dup
      // 202: dload 6
      // 204: dload 8
      // 206: dload 10
      // 208: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 20b: aload 0
      // 20c: invokespecial org/rusherhack/client/api/system/waypoint/Waypoint.<init> (Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/class_243;Lorg/rusherhack/client/api/utils/objects/Dimension;)V
      // 20f: dup
      // 210: iload 13
      // 212: ldc2_w -1202864047264195751
      // 215: lload 2
      // 216: invokedynamic È (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: aload 4
      // 21d: ifnull 251
      // 220: ldc2_w -1206637949774757341
      // 223: lload 2
      // 224: invokedynamic æ (JJ)Z bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ifeq 247
      // 22c: goto 239
      // 22f: ldc2_w -1202748437148413328
      // 232: lload 2
      // 233: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: athrow
      // 239: bipush 0
      // 23a: goto 248
      // 23d: ldc2_w -1202748437148413328
      // 240: lload 2
      // 241: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: bipush 1
      // 248: ldc2_w -1202707816805574571
      // 24b: lload 2
      // 24c: invokedynamic æ (ZJJ)V bsm=org/rusherhack/client/impl/C_C0B028.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: areturn
   }

   public void ͷ(Waypoint var1) {
      long var2 = c ^ 134708031817757L;
      super.ý(var1);
      e<"È">(e<"È">(e<"Ì">(-5347336664003546089L, var2), -5349099529217932722L, var2), this, -5348403195531289599L, var2);
   }

   public C_C0B028() {
      long var1 = c ^ 119024795425582L;
      super(WindowViewHandlerBase.$(d<"r">(3645, 3111309614028080955L ^ var1)));
   }

   static {
      d();
      long var0 = c ^ 57724964414202L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "¦ùå¥^§¢¹ä²]\u008c¿þ\u00855Þ\u009c0ã\u008am,n\u0085ñ[,úÑ?\"\u0018SH`\u0016\u0096±e·î\u001b'ÀNÿÉ\u0006Ô\u0001å¸@R+\u0091 Ñ\u00947ü«ÝÛ\u0014¦\"\u0014\u0005x\u0089>U\u009a7'L!ö\u008918\u0002\u0014y,L¸ï\u0010ééhJE»ÏU\u0017z\u0002ß\u000eC(º\u0010\u0088t\u000eñ\u008e[]Ë\u008d\u0005§n=Fãr\u0010¥ùtR \u0017N\u0090?XÂÃ\u00836\b\u0017";
      int var8 = "¦ùå¥^§¢¹ä²]\u008c¿þ\u00855Þ\u009c0ã\u008am,n\u0085ñ[,úÑ?\"\u0018SH`\u0016\u0096±e·î\u001b'ÀNÿÉ\u0006Ô\u0001å¸@R+\u0091 Ñ\u00947ü«ÝÛ\u0014¦\"\u0014\u0005x\u0089>U\u009a7'L!ö\u008918\u0002\u0014y,L¸ï\u0010ééhJE»ÏU\u0017z\u0002ß\u000eC(º\u0010\u0088t\u000eñ\u008e[]Ë\u008d\u0005§n=Fãr\u0010¥ùtR \u0017N\u0090?XÂÃ\u00836\b\u0017"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     n = var9;
                     o = new String[8];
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

                  var6 = "[\u0089\u0005óý©\u0081ÅÅ|ìnaj%\u0011\u0010PbVy\u0094¹\u0012VzBâ^[¤}%";
                  var8 = "[\u0089\u0005óý©\u0081ÅÅ|ìnaj%\u0011\u0010PbVy\u0094¹\u0012VzBâ^[¤}%".length();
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

   private static String d(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28663;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_C0B028", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C0B028" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 63;
               case 1 -> 5;
               case 2 -> 44;
               case 3 -> 31;
               case 4 -> 6;
               case 5 -> 28;
               case 6 -> 39;
               case 7 -> 43;
               case 8 -> 37;
               case 9 -> 60;
               case 10 -> 62;
               case 11 -> 19;
               case 12 -> 10;
               case 13 -> 13;
               case 14 -> 0;
               case 15 -> 25;
               case 16 -> 24;
               case 17 -> 53;
               case 18 -> 41;
               case 19 -> 58;
               case 20 -> 18;
               case 21 -> 34;
               case 22 -> 15;
               case 23 -> 47;
               case 24 -> 23;
               case 25 -> 55;
               case 26 -> 42;
               case 27 -> 8;
               case 28 -> 27;
               case 29 -> 29;
               case 30 -> 17;
               case 31 -> 32;
               case 32 -> 57;
               case 33 -> 11;
               case 34 -> 2;
               case 35 -> 4;
               case 36 -> 59;
               case 37 -> 48;
               case 38 -> 49;
               case 39 -> 61;
               case 40 -> 22;
               case 41 -> 46;
               case 42 -> 40;
               case 43 -> 56;
               case 44 -> 36;
               case 45 -> 51;
               case 46 -> 14;
               case 47 -> 52;
               case 48 -> 12;
               case 49 -> 9;
               case 50 -> 3;
               case 51 -> 33;
               case 52 -> 50;
               case 53 -> 26;
               case 54 -> 16;
               case 55 -> 1;
               case 56 -> 7;
               case 57 -> 20;
               case 58 -> 30;
               case 59 -> 38;
               case 60 -> 45;
               case 61 -> 54;
               case 62 -> 35;
               default -> 21;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      q[0] = "m6sxS2q,q$I&a/:5M.g*`x@7kja\"H+qj{4K\"a0gxe.o!z%H(l";
      q[1] = "\u0012xX\u0013\t\u001e\u001epYX@\u0016\u0002x[\u0013$\u0002\u001eypQ\u000b\u001c\u0014yA";
      q[2] = double.class;
      r[2] = "java/lang/Double";
      q[3] = "\u0019>DKQS\u00121U\u0004,K\u00016\\M";
      q[4] = "\u0011-B[\tN\r7@\u0007\u0013Z\u001d4\u000b\u0016\u0014I\u001bqV\u0010\u000fO\u00171B[(^\n+L\u001b\u001c";
      q[5] = boolean.class;
      r[5] = "java/lang/Boolean";
      q[6] = "\u0015\u000fp[F\u0017\t\u0015r\u0007\\\u0003\u0019\u00169\u0016X\u000b\u001f\u0013c[U\u0012\u0013Sb\u001c\u001a\u0015\u0013\u0013s\u001aCL-\u0014y\u0011[\u0015,\u0014r\u0002|\u0003\u0014\u0019{\u0010F \u001b\u000er";
      q[7] = "\ny6\u0010\"6\u0006q7[k>\u001ay5\u0010\u000f*\u0006x\u0014\\/<\nb";
      q[8] = ";\u0002Z\u0003e+'\u0018X_\u007f?7\u001b\u0013N{71\u001eI\u0003~3$\u001c\u0013Ԛ";
      q[9] = "I\":CkfB-+\f\u0006bB1\u001fG4\u007fF-/G";
      q[10] = void.class;
      r[10] = "java/lang/Void";
      q[11] = "<UU'\u0019\b OW{\u0003\u001c0L\u001cj\u0007\u00146IF'\n\r:\tAp\u0018\t6J\u001c~\n\u0004#H[g\u001fS\u0004FKy\u0004\u0014=S";
      q[12] = "i5\u0003\u001bf7u/\u0001G|#e,JVx+c)\u0010\u001b}/v+Jӯ";
      q[13] = "k\"\"\u000er\fk\"5R~\u0003qi5L~\u0016v\u0018g\u0015.";
      q[14] = "Jin\u001f\\}VslCFiFp'RAz@5|EGdV5]XCmW";
      q[15] = "\u001dqUCTO\u0001kW\u001fN[\u0011h\u001c\u000eJS\u0017mFCOW\u0002o\u001c\u0096";
      q[16] = "zb\u0003MkCfx\u0001\u0011qWv{J\u0000u_p~\u0010MxF|>\u0007\fwP|wJ vXsy\u0003\u0016kWay\u000b\r";
      q[17] = "gp/w|c{j-+fwkif:b\u007fml<wё";
      q[18] = "]~Y\u001a2EVqHUSK]zL\u000f";
      q[19] = " c B\u001cJ/f$&3c\\]+\u0018EAr2$\u001dA";
      q[20] = "B\u001fTUbZXT\u000e+|\u000fFl\u0015gt\u001fPA\u0003+*\u001bAT\u000b\u0011q\u0000\u0004Fn";
      q[21] = "T}\u007fjAiN6%\u0014_<P\u000e>OL+M!*\u0014\n7H$)vT3\u0017?E";
      q[22] = "\u001d2\\\u000e\u0010_D(\u0017\u0003*ϊ-1\u001d]TN\u0015+V\u0007*\u0000R8\u001f\u0002Z]Sw\u001ag";
      q[23] = "ol01D/<ob=8lorb\u001c_qhm`WRo8mp-\tzga\u000fk\u0000|kbm0Vkc\f";
      q[24] = "#\u000ekM*S$B1\u001b\u0013϶\u0018\u0003n\u001d~CzX8\nv-";
      q[25] = "]\u001fqk\u0017M\u000b\u0001(azPaF)j\u0019\u0010\u0003\u0018-5\u0002|[\u001a+m\u0016\u001e\u0005\u001etvz";
      q[26] = "+(@<6&u,\u001f'Z8v\nC 7>Z'_2Z~w*G38 su\\_";
      q[27] = "=\u000bfgH m\u0010&'9(m\u001e[ _#c\u000e9~[|xb# \u00039qZ9kYG";
      q[28] = "{,ND^nag\u0014:@;\u007f_\u000fxT1eQ\u001eXB=\u007f\u0016IS\u0012+rq\u0019HRk\u0003";
      q[29] = "\u0016vsj,\u0013\u001b=zj\\˞|nw::\u0006D=th6z";
      q[30] = "\u000e\u0013M8M\nUVQg(я3PT`K^Q\u000eP?P2";
      q[31] = "\u0018\fU]BiF\b\nF.`E\fMWOmYj\u000fD_r\u001f\u0001A\u0005L:\"V\tUCe@\r_BK\u000b";
      q[32] = "?[Q\fPs8\u0017\u000bZiǩ\u0004VT\\\u0004cf\r\u0002K\f\r:\u0018\rU\u00066<\u000bRTi";
      q[33] = "\u00147m\u0019\r\u001e\u000e|7g\u0013K\u0010D,-\u001bA\b`>\u0001|\u001aTf:\t\u001eA\u0002q2g";
      q[34] = "<\u00116T{\u00013\u001420^0AuRwC*@/=\u000e\"\nn@2\u000b&";
      q[35] = "!\u0018=49n.\u001d9P\u001dLMfK\n[1/\u001db24>*\u0019";
      q[36] = "<~\"O\b 15+Ox\u0381Ve7D\u00179?h|M\u0017";
      q[37] = "xl2\be\f!vy\u0005_̓H(6\u0010g\t8u7_blve(\u00030Wpvw\u0002_";
      q[38] = "{\u001aB[7h&\u001b\r^Rc)\u0019~\u0005;r \b_cn /\b]\u00015v8\u00003] y&\n\b[3&'e";
      q[39] = "5\u0013\u0005Ozml\tNB@d\u0005YOX.`w\t\u001f\u001b?\r4Y\u0000H-\u007fd\tCY@";
      q[40] = "V?B&\u001b)\u001b&Pyybg|Hy\u001a\"\u0005\"L&\u0001N] J~\u0015,\u0003$\u0015ey";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = n(1313901277405777L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1313901277405777L, 0L);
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
                     q[var4] = var19;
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
               var23 = n(1313901277405777L, 0L);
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
         if (var8 != 'M' && var8 != 249 && var8 != 204 && var8 != 214) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C0B028" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
