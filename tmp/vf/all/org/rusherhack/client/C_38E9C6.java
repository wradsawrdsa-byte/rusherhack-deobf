package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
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
import net.minecraft.class_1282;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinDamageSources;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_38E9C6 implements Globals {
   private static final class_1282 à;
   private static final Long2ObjectMap<class_2680> ɻ;
   private static final ThreadLocal<C_607CFE> ƍ;
   private static final Int2ObjectMap<double[]> ĳ;
   private static final long a = C_D10D50.a(-2497849483964804194L, 3918591366636192426L, MethodHandles.lookup().lookupClass()).a(85997218330034L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[188];
   private static final String[] f = new String[188];

   public static class_2680 Ɛ(class_2338 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_38E9C6.a J
      // 03: ldc2_w 111338902910059
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3866050106119252678
      // 0b: lload 1
      // 0c: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w 3863794003631643563
      // 18: lload 1
      // 19: invokedynamic î (JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectMap; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: aload 4
      // 20: ldc2_w 3859910392521017110
      // 23: lload 1
      // 24: invokedynamic Ð (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w 3867550467291144946
      // 2c: lload 1
      // 2d: invokedynamic Ð (Ljava/lang/Object;JJJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: checkcast net/minecraft/class_2680
      // 35: dup
      // 36: astore 0
      // 37: iload 3
      // 38: ifeq 81
      // 3b: ifnull 57
      // 3e: goto 4b
      // 41: ldc2_w 3864993657606182911
      // 44: lload 1
      // 45: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: areturn
      // 4d: ldc2_w 3864993657606182911
      // 50: lload 1
      // 51: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 4
      // 59: ldc2_w 3865375770114484799
      // 5c: lload 1
      // 5d: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: aload 4
      // 64: ldc2_w 3859660891216018430
      // 67: lload 1
      // 68: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aload 4
      // 6f: ldc2_w 3862514936012510509
      // 72: lload 1
      // 73: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldc2_w 3861264205171870193
      // 7b: lload 1
      // 7c: invokedynamic Ó (IIIJJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: areturn
   }

   private static boolean Š(double param0, double param2, double param4, class_243 param6, class_3726 param7, boolean param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 39612722284957
      // 006: lxor
      // 007: lstore 9
      // 009: ldc2_w 5214535301015027859
      // 00c: lload 9
      // 00e: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 11
      // 015: aload 6
      // 017: astore 26
      // 019: dload 0
      // 01a: aload 26
      // 01c: ldc2_w 5215196082188900050
      // 01f: lload 9
      // 021: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: iload 11
      // 028: ifne 0de
      // 02b: ldc2_w 5211165524806117698
      // 02e: lload 9
      // 030: invokedynamic Ó (DDJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ifne 0cf
      // 038: goto 046
      // 03b: ldc2_w 5212201907887368713
      // 03e: lload 9
      // 040: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: dload 2
      // 047: aload 26
      // 049: ldc2_w 5212341787065490570
      // 04c: lload 9
      // 04e: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: iload 11
      // 055: ifne 0de
      // 058: goto 066
      // 05b: ldc2_w 5212201907887368713
      // 05e: lload 9
      // 060: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: ldc2_w 5211165524806117698
      // 069: lload 9
      // 06b: invokedynamic Ó (DDJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ifne 0cf
      // 073: goto 081
      // 076: ldc2_w 5212201907887368713
      // 079: lload 9
      // 07b: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: dload 4
      // 083: aload 26
      // 085: ldc2_w 5214188084258131537
      // 088: lload 9
      // 08a: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: iload 11
      // 091: ifne 0de
      // 094: goto 0a2
      // 097: ldc2_w 5212201907887368713
      // 09a: lload 9
      // 09c: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: ldc2_w 5211165524806117698
      // 0a5: lload 9
      // 0a7: invokedynamic Ó (DDJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ifne 0cf
      // 0af: goto 0bd
      // 0b2: ldc2_w 5212201907887368713
      // 0b5: lload 9
      // 0b7: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: bipush 2
      // 0be: bipush 3
      // 0bf: ixor
      // 0c0: dup
      // 0c1: dup
      // 0c2: pop2
      // 0c3: ireturn
      // 0c4: ldc2_w 5212201907887368713
      // 0c7: lload 9
      // 0c9: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: ldc2_w -1.0E-7
      // 0d2: aload 26
      // 0d4: ldc2_w 5215196082188900050
      // 0d7: lload 9
      // 0d9: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: dload 0
      // 0df: ldc2_w 5214670515591812011
      // 0e2: lload 9
      // 0e4: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: dstore 12
      // 0eb: ldc2_w -1.0E-7
      // 0ee: aload 26
      // 0f0: ldc2_w 5212341787065490570
      // 0f3: lload 9
      // 0f5: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: dload 2
      // 0fb: ldc2_w 5214670515591812011
      // 0fe: lload 9
      // 100: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: dstore 14
      // 107: ldc2_w -1.0E-7
      // 10a: aload 26
      // 10c: ldc2_w 5214188084258131537
      // 10f: lload 9
      // 111: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: dload 4
      // 118: ldc2_w 5214670515591812011
      // 11b: lload 9
      // 11d: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: dstore 16
      // 124: ldc2_w -1.0E-7
      // 127: dload 0
      // 128: aload 26
      // 12a: ldc2_w 5215196082188900050
      // 12d: lload 9
      // 12f: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w 5214670515591812011
      // 137: lload 9
      // 139: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: dstore 18
      // 140: ldc2_w -1.0E-7
      // 143: dload 2
      // 144: aload 26
      // 146: ldc2_w 5212341787065490570
      // 149: lload 9
      // 14b: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w 5214670515591812011
      // 153: lload 9
      // 155: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: dstore 20
      // 15c: ldc2_w -1.0E-7
      // 15f: dload 4
      // 161: aload 26
      // 163: ldc2_w 5214188084258131537
      // 166: lload 9
      // 168: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 5214670515591812011
      // 170: lload 9
      // 172: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: dstore 22
      // 179: dload 18
      // 17b: ldc2_w 5210993065777677724
      // 17e: lload 9
      // 180: invokedynamic Ó (DJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: istore 24
      // 187: dload 20
      // 189: ldc2_w 5210993065777677724
      // 18c: lload 9
      // 18e: invokedynamic Ó (DJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: istore 25
      // 195: dload 22
      // 197: ldc2_w 5210993065777677724
      // 19a: lload 9
      // 19c: invokedynamic Ó (DJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: istore 6
      // 1a3: new net/minecraft/class_2338$class_2339
      // 1a6: dup
      // 1a7: iload 24
      // 1a9: iload 25
      // 1ab: iload 6
      // 1ad: invokespecial net/minecraft/class_2338$class_2339.<init> (III)V
      // 1b0: astore 27
      // 1b2: dload 0
      // 1b3: dload 2
      // 1b4: dload 4
      // 1b6: aload 26
      // 1b8: aload 27
      // 1ba: aload 7
      // 1bc: iload 8
      // 1be: ldc2_w 5214115962753547767
      // 1c1: lload 9
      // 1c3: invokedynamic Ó (DDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: dup
      // 1c9: astore 28
      // 1cb: iload 11
      // 1cd: ifne 1e3
      // 1d0: ifnull 211
      // 1d3: goto 1e1
      // 1d6: ldc2_w 5212201907887368713
      // 1d9: lload 9
      // 1db: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: aload 28
      // 1e3: ldc2_w 5212915826909260484
      // 1e6: lload 9
      // 1e8: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ldc2_w 5218840877247136385
      // 1f0: lload 9
      // 1f2: invokedynamic î (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: if_acmpne 20c
      // 1fa: bipush 5
      // 1fb: bipush 2
      // 1fc: ishr
      // 1fd: dup
      // 1fe: dup
      // 1ff: pop2
      // 200: ireturn
      // 201: ldc2_w 5212201907887368713
      // 204: lload 9
      // 206: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: bipush 0
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: ireturn
      // 211: dload 12
      // 213: dload 18
      // 215: dsub
      // 216: dstore 12
      // 218: dload 14
      // 21a: dload 20
      // 21c: dsub
      // 21d: dstore 14
      // 21f: dload 16
      // 221: dload 22
      // 223: dsub
      // 224: dstore 16
      // 226: dload 12
      // 228: ldc2_w 5219622607347635149
      // 22b: lload 9
      // 22d: invokedynamic Ó (DJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: istore 29
      // 234: dload 14
      // 236: ldc2_w 5219622607347635149
      // 239: lload 9
      // 23b: invokedynamic Ó (DJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: istore 30
      // 242: dload 16
      // 244: ldc2_w 5219622607347635149
      // 247: lload 9
      // 249: invokedynamic Ó (DJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: istore 31
      // 250: iload 29
      // 252: iload 11
      // 254: ifne 27b
      // 257: ifne 279
      // 25a: goto 268
      // 25d: ldc2_w 5212201907887368713
      // 260: lload 9
      // 262: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: ldc2_w 1.7976931348623157E308
      // 26b: goto 27f
      // 26e: ldc2_w 5212201907887368713
      // 271: lload 9
      // 273: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: iload 29
      // 27b: i2d
      // 27c: dload 12
      // 27e: ddiv
      // 27f: dstore 32
      // 281: iload 30
      // 283: iload 11
      // 285: ifne 2ac
      // 288: ifne 2aa
      // 28b: goto 299
      // 28e: ldc2_w 5212201907887368713
      // 291: lload 9
      // 293: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: athrow
      // 299: ldc2_w 1.7976931348623157E308
      // 29c: goto 2b0
      // 29f: ldc2_w 5212201907887368713
      // 2a2: lload 9
      // 2a4: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: athrow
      // 2aa: iload 30
      // 2ac: i2d
      // 2ad: dload 14
      // 2af: ddiv
      // 2b0: dstore 12
      // 2b2: iload 31
      // 2b4: iload 11
      // 2b6: ifne 2dd
      // 2b9: ifne 2db
      // 2bc: goto 2ca
      // 2bf: ldc2_w 5212201907887368713
      // 2c2: lload 9
      // 2c4: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: athrow
      // 2ca: ldc2_w 1.7976931348623157E308
      // 2cd: goto 2e1
      // 2d0: ldc2_w 5212201907887368713
      // 2d3: lload 9
      // 2d5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: athrow
      // 2db: iload 31
      // 2dd: i2d
      // 2de: dload 16
      // 2e0: ddiv
      // 2e1: dstore 14
      // 2e3: dload 32
      // 2e5: iload 29
      // 2e7: ifle 306
      // 2ea: dconst_1
      // 2eb: dload 18
      // 2ed: ldc2_w 5219256051044814215
      // 2f0: lload 9
      // 2f2: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: dsub
      // 2f8: goto 312
      // 2fb: ldc2_w 5212201907887368713
      // 2fe: lload 9
      // 300: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: athrow
      // 306: dload 18
      // 308: ldc2_w 5219256051044814215
      // 30b: lload 9
      // 30d: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: dmul
      // 313: dstore 16
      // 315: dload 12
      // 317: iload 30
      // 319: ifle 338
      // 31c: dconst_1
      // 31d: dload 20
      // 31f: ldc2_w 5219256051044814215
      // 322: lload 9
      // 324: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: dsub
      // 32a: goto 344
      // 32d: ldc2_w 5212201907887368713
      // 330: lload 9
      // 332: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: athrow
      // 338: dload 20
      // 33a: ldc2_w 5219256051044814215
      // 33d: lload 9
      // 33f: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: dmul
      // 345: dstore 18
      // 347: dload 14
      // 349: iload 31
      // 34b: ifle 36a
      // 34e: dconst_1
      // 34f: dload 22
      // 351: ldc2_w 5219256051044814215
      // 354: lload 9
      // 356: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: dsub
      // 35c: goto 376
      // 35f: ldc2_w 5212201907887368713
      // 362: lload 9
      // 364: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: athrow
      // 36a: dload 22
      // 36c: ldc2_w 5219256051044814215
      // 36f: lload 9
      // 371: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: dmul
      // 377: dstore 20
      // 379: dload 16
      // 37b: dconst_1
      // 37c: dcmpg
      // 37d: ifle 3c2
      // 380: dload 18
      // 382: dconst_1
      // 383: dcmpg
      // 384: iload 11
      // 386: ifne 3d5
      // 389: ifle 3c2
      // 38c: goto 39a
      // 38f: ldc2_w 5212201907887368713
      // 392: lload 9
      // 394: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: athrow
      // 39a: dload 20
      // 39c: dconst_1
      // 39d: dcmpg
      // 39e: iload 11
      // 3a0: ifne 4d8
      // 3a3: goto 3b1
      // 3a6: ldc2_w 5212201907887368713
      // 3a9: lload 9
      // 3ab: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: athrow
      // 3b1: ifgt 4d4
      // 3b4: goto 3c2
      // 3b7: ldc2_w 5212201907887368713
      // 3ba: lload 9
      // 3bc: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: athrow
      // 3c2: dload 16
      // 3c4: dload 18
      // 3c6: dcmpg
      // 3c7: goto 3d5
      // 3ca: ldc2_w 5212201907887368713
      // 3cd: lload 9
      // 3cf: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: athrow
      // 3d5: iload 11
      // 3d7: ifne 43d
      // 3da: ifge 438
      // 3dd: goto 3eb
      // 3e0: ldc2_w 5212201907887368713
      // 3e3: lload 9
      // 3e5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: athrow
      // 3eb: dload 16
      // 3ed: dload 20
      // 3ef: dcmpg
      // 3f0: iload 11
      // 3f2: ifne 42b
      // 3f5: goto 403
      // 3f8: ldc2_w 5212201907887368713
      // 3fb: lload 9
      // 3fd: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: athrow
      // 403: ifge 426
      // 406: goto 414
      // 409: ldc2_w 5212201907887368713
      // 40c: lload 9
      // 40e: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: athrow
      // 414: iload 24
      // 416: iload 29
      // 418: iadd
      // 419: istore 24
      // 41b: dload 16
      // 41d: dload 32
      // 41f: dadd
      // 420: dstore 16
      // 422: dload 0
      // 423: goto 474
      // 426: iload 6
      // 428: iload 31
      // 42a: iadd
      // 42b: istore 6
      // 42d: dload 20
      // 42f: dload 14
      // 431: dadd
      // 432: dstore 20
      // 434: dload 0
      // 435: goto 474
      // 438: dload 18
      // 43a: dload 20
      // 43c: dcmpg
      // 43d: iload 11
      // 43f: ifne 46a
      // 442: ifge 465
      // 445: goto 453
      // 448: ldc2_w 5212201907887368713
      // 44b: lload 9
      // 44d: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: athrow
      // 453: iload 25
      // 455: iload 30
      // 457: iadd
      // 458: istore 25
      // 45a: dload 18
      // 45c: dload 12
      // 45e: dadd
      // 45f: dstore 18
      // 461: dload 0
      // 462: goto 474
      // 465: iload 6
      // 467: iload 31
      // 469: iadd
      // 46a: istore 6
      // 46c: dload 20
      // 46e: dload 14
      // 470: dadd
      // 471: dstore 20
      // 473: dload 0
      // 474: dload 2
      // 475: dload 4
      // 477: aload 26
      // 479: aload 27
      // 47b: iload 24
      // 47d: iload 25
      // 47f: iload 6
      // 481: ldc2_w 5211986221693096987
      // 484: lload 9
      // 486: invokedynamic Ð (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2338$class_2339; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: aload 7
      // 48d: iload 8
      // 48f: ldc2_w 5214115962753547767
      // 492: lload 9
      // 494: invokedynamic Ó (DDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: dup
      // 49a: astore 28
      // 49c: ifnull 379
      // 49f: aload 28
      // 4a1: iload 11
      // 4a3: ifne 49c
      // 4a6: ldc2_w 5212915826909260484
      // 4a9: lload 9
      // 4ab: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: ldc2_w 5218840877247136385
      // 4b3: lload 9
      // 4b5: invokedynamic î (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: if_acmpne 4cf
      // 4bd: bipush 4
      // 4be: bipush 5
      // 4bf: ixor
      // 4c0: dup
      // 4c1: dup
      // 4c2: pop2
      // 4c3: ireturn
      // 4c4: ldc2_w 5212201907887368713
      // 4c7: lload 9
      // 4c9: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ce: athrow
      // 4cf: bipush 0
      // 4d0: bipush 1
      // 4d1: dup
      // 4d2: pop2
      // 4d3: ireturn
      // 4d4: bipush 1
      // 4d5: dup
      // 4d6: dup
      // 4d7: pop2
      // 4d8: ireturn
   }

   public static float ʱ(class_1511 var0, class_1309 var1, boolean var2, int var3) {
      long var4 = a ^ 7701518199271L;
      return b<"Ó">(b<"Ð">(var0, 7502461482113011002L, var4), 6.0F, b<"î">(7504919435611307690L, var4), var1, var2, var3, 7506938578907906853L, var4);
   }

   public static class_2680 Ζ(int param0, int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 63405617301852
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 617456040217368561
      // 00b: lload 3
      // 00c: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: iload 0
      // 014: istore 6
      // 016: ldc2_w 624051141985809807
      // 019: lload 3
      // 01a: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w 623343045590154789
      // 022: lload 3
      // 023: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: iload 5
      // 02a: ifeq 076
      // 02d: iload 1
      // 02e: ldc2_w 617632926482442839
      // 031: lload 3
      // 032: invokedynamic Ð (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ifeq 064
      // 03a: goto 047
      // 03d: ldc2_w 618237421817637576
      // 040: lload 3
      // 041: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: ldc2_w 622784016139565092
      // 04a: lload 3
      // 04b: invokedynamic î (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 621006934714922034
      // 053: lload 3
      // 054: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: areturn
      // 05a: ldc2_w 618237421817637576
      // 05d: lload 3
      // 05e: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: ldc2_w 617298851525167862
      // 067: lload 3
      // 068: invokedynamic î (JJ)Ljava/lang/ThreadLocal; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w 617858933185513186
      // 070: lload 3
      // 071: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: checkcast org/rusherhack/client/C_607CFE
      // 079: dup
      // 07a: astore 0
      // 07b: iload 5
      // 07d: ifeq 0b9
      // 080: ldc2_w 622612692384167568
      // 083: lload 3
      // 084: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w 624051141985809807
      // 08c: lload 3
      // 08d: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w 623343045590154789
      // 095: lload 3
      // 096: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: if_acmpeq 117
      // 09e: goto 0ab
      // 0a1: ldc2_w 618237421817637576
      // 0a4: lload 3
      // 0a5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: goto 0b9
      // 0af: ldc2_w 618237421817637576
      // 0b2: lload 3
      // 0b3: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: dup
      // 0ba: sipush 10509
      // 0bd: ldc2_w 6149507043034471705
      // 0c0: lload 3
      // 0c1: lxor
      // 0c2: invokedynamic n (IJ)I bsm=org/rusherhack/client/C_38E9C6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 0
      // 0c8: dup_x2
      // 0c9: aconst_null
      // 0ca: dup
      // 0cb: aload 0
      // 0cc: dup_x1
      // 0cd: ldc2_w 624051141985809807
      // 0d0: lload 3
      // 0d1: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w 623343045590154789
      // 0d9: lload 3
      // 0da: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w 622612692384167568
      // 0e2: lload 3
      // 0e3: invokedynamic â (Ljava/lang/Object;Lnet/minecraft/class_1937;JJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w 625634533028111424
      // 0eb: lload 3
      // 0ec: invokedynamic â (Ljava/lang/Object;Lnet/minecraft/class_2791;JJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w 623040578200342663
      // 0f4: lload 3
      // 0f5: invokedynamic â (Ljava/lang/Object;Lnet/minecraft/class_2826;JJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: dup_x1
      // 0fb: ldc2_w 619311133375481525
      // 0fe: lload 3
      // 0ff: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: dup_x1
      // 105: ldc2_w 625513635618618235
      // 108: lload 3
      // 109: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w 622451021082099379
      // 111: lload 3
      // 112: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: iload 6
      // 119: bipush 4
      // 11a: bipush 1
      // 11b: dup
      // 11c: pop2
      // 11d: ishr
      // 11e: istore 7
      // 120: iload 2
      // 121: bipush 4
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: ishr
      // 126: istore 8
      // 128: iload 7
      // 12a: aload 0
      // 12b: ldc2_w 622451021082099379
      // 12e: lload 3
      // 12f: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: iload 5
      // 136: ifeq 162
      // 139: if_icmpne 165
      // 13c: goto 149
      // 13f: ldc2_w 618237421817637576
      // 142: lload 3
      // 143: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: iload 8
      // 14b: aload 0
      // 14c: ldc2_w 625513635618618235
      // 14f: lload 3
      // 150: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: goto 162
      // 158: ldc2_w 618237421817637576
      // 15b: lload 3
      // 15c: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: if_icmpeq 1d9
      // 165: aload 0
      // 166: sipush 28181
      // 169: ldc2_w 590719476143282693
      // 16c: lload 3
      // 16d: lxor
      // 16e: invokedynamic n (IJ)I bsm=org/rusherhack/client/C_38E9C6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: iload 8
      // 175: aload 0
      // 176: dup_x1
      // 177: dup_x2
      // 178: iload 7
      // 17a: ldc2_w 622451021082099379
      // 17d: lload 3
      // 17e: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w 625513635618618235
      // 186: lload 3
      // 187: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w 624051141985809807
      // 18f: lload 3
      // 190: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w 623343045590154789
      // 198: lload 3
      // 199: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: iload 7
      // 1a0: iload 8
      // 1a2: ldc2_w 621657837776657609
      // 1a5: lload 3
      // 1a6: invokedynamic î (JJ)Lnet/minecraft/class_2806; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: bipush 3
      // 1ac: bipush 3
      // 1ad: ixor
      // 1ae: bipush 1
      // 1af: dup
      // 1b0: pop2
      // 1b1: ldc2_w 618278802075766556
      // 1b4: lload 3
      // 1b5: invokedynamic Ð (Ljava/lang/Object;IILjava/lang/Object;ZJJ)Lnet/minecraft/class_2791; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w 625634533028111424
      // 1bd: lload 3
      // 1be: invokedynamic â (Ljava/lang/Object;Lnet/minecraft/class_2791;JJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ldc2_w 619311133375481525
      // 1c6: lload 3
      // 1c7: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: goto 1d9
      // 1cf: ldc2_w 618237421817637576
      // 1d2: lload 3
      // 1d3: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 0
      // 1da: ldc2_w 625634533028111424
      // 1dd: lload 3
      // 1de: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ifnonnull 203
      // 1e6: ldc2_w 622300811493373543
      // 1e9: lload 3
      // 1ea: invokedynamic î (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w 621006934714922034
      // 1f2: lload 3
      // 1f3: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: areturn
      // 1f9: ldc2_w 618237421817637576
      // 1fc: lload 3
      // 1fd: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: ldc2_w 624051141985809807
      // 206: lload 3
      // 207: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w 623343045590154789
      // 20f: lload 3
      // 210: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: iload 1
      // 216: ldc2_w 620344891961362535
      // 219: lload 3
      // 21a: invokedynamic Ð (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: dup
      // 220: istore 7
      // 222: aload 0
      // 223: ldc2_w 619311133375481525
      // 226: lload 3
      // 227: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: if_icmpeq 297
      // 22f: aload 0
      // 230: ldc2_w 625634533028111424
      // 233: lload 3
      // 234: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w 624411379952106149
      // 23c: lload 3
      // 23d: invokedynamic Ð (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: astore 8
      // 244: iload 7
      // 246: iload 5
      // 248: ifeq 25d
      // 24b: iflt 280
      // 24e: goto 25b
      // 251: ldc2_w 618237421817637576
      // 254: lload 3
      // 255: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: athrow
      // 25b: iload 7
      // 25d: aload 8
      // 25f: arraylength
      // 260: if_icmpge 280
      // 263: aload 0
      // 264: dup
      // 265: aload 8
      // 267: iload 7
      // 269: aaload
      // 26a: ldc2_w 623040578200342663
      // 26d: lload 3
      // 26e: invokedynamic â (Ljava/lang/Object;Lnet/minecraft/class_2826;JJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: goto 28c
      // 276: ldc2_w 618237421817637576
      // 279: lload 3
      // 27a: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: aload 0
      // 281: dup
      // 282: aconst_null
      // 283: ldc2_w 623040578200342663
      // 286: lload 3
      // 287: invokedynamic â (Ljava/lang/Object;Lnet/minecraft/class_2826;JJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: iload 7
      // 28e: ldc2_w 619311133375481525
      // 291: lload 3
      // 292: invokedynamic â (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: aload 0
      // 298: ldc2_w 623040578200342663
      // 29b: lload 3
      // 29c: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2826; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: iload 5
      // 2a3: ifeq 2cd
      // 2a6: ifnull 2eb
      // 2a9: goto 2b6
      // 2ac: ldc2_w 618237421817637576
      // 2af: lload 3
      // 2b0: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: athrow
      // 2b6: aload 0
      // 2b7: ldc2_w 623040578200342663
      // 2ba: lload 3
      // 2bb: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2826; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: goto 2cd
      // 2c3: ldc2_w 618237421817637576
      // 2c6: lload 3
      // 2c7: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: athrow
      // 2cd: iload 5
      // 2cf: ifeq 312
      // 2d2: ldc2_w 617981625525903156
      // 2d5: lload 3
      // 2d6: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ifeq 308
      // 2de: goto 2eb
      // 2e1: ldc2_w 618237421817637576
      // 2e4: lload 3
      // 2e5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: athrow
      // 2eb: ldc2_w 622300811493373543
      // 2ee: lload 3
      // 2ef: invokedynamic î (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ldc2_w 621006934714922034
      // 2f7: lload 3
      // 2f8: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: areturn
      // 2fe: ldc2_w 618237421817637576
      // 301: lload 3
      // 302: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: athrow
      // 308: aload 0
      // 309: ldc2_w 623040578200342663
      // 30c: lload 3
      // 30d: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2826; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: iload 6
      // 314: sipush 3834
      // 317: ldc2_w 5348478488433179371
      // 31a: lload 3
      // 31b: lxor
      // 31c: invokedynamic n (IJ)I bsm=org/rusherhack/client/C_38E9C6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: bipush 1
      // 322: dup
      // 323: pop2
      // 324: iand
      // 325: iload 1
      // 326: sipush 18844
      // 329: ldc2_w 3087610813075750286
      // 32c: lload 3
      // 32d: lxor
      // 32e: invokedynamic n (IJ)I bsm=org/rusherhack/client/C_38E9C6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: bipush 1
      // 334: dup
      // 335: pop2
      // 336: iand
      // 337: iload 2
      // 338: sipush 18844
      // 33b: ldc2_w 3087610813075750286
      // 33e: lload 3
      // 33f: lxor
      // 340: invokedynamic n (IJ)I bsm=org/rusherhack/client/C_38E9C6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: bipush 1
      // 346: dup
      // 347: pop2
      // 348: iand
      // 349: ldc2_w 623048240111250445
      // 34c: lload 3
      // 34d: invokedynamic Ð (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: areturn
   }

   private static class_3965 ɗ(double param0, double param2, double param4, class_243 param6, class_2338 param7, class_3726 param8, boolean param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 17040302096707
      // 006: lxor
      // 007: lstore 10
      // 009: ldc2_w -9186240142134310835
      // 00c: lload 10
      // 00e: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 12
      // 015: aload 6
      // 017: astore 13
      // 019: aload 7
      // 01b: ldc2_w -9185168347431627650
      // 01e: lload 10
      // 020: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: dup
      // 026: astore 6
      // 028: ldc2_w -9185724888203737552
      // 02b: lload 10
      // 02d: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: iload 12
      // 034: ifne 04a
      // 037: ifne 09e
      // 03a: goto 048
      // 03d: ldc2_w -9184144220986301737
      // 040: lload 10
      // 042: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: iload 9
      // 04a: iload 12
      // 04c: ifne 0bf
      // 04f: ifeq 0ab
      // 052: goto 060
      // 055: ldc2_w -9184144220986301737
      // 058: lload 10
      // 05a: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 6
      // 062: ldc2_w -9183038658244277614
      // 065: lload 10
      // 067: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -9186016734774583059
      // 06f: lload 10
      // 071: invokedynamic Ð (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc_w 1200.0
      // 079: fcmpg
      // 07a: iload 12
      // 07c: ifne 0bf
      // 07f: goto 08d
      // 082: ldc2_w -9184144220986301737
      // 085: lload 10
      // 087: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ifge 0ab
      // 090: goto 09e
      // 093: ldc2_w -9184144220986301737
      // 096: lload 10
      // 098: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aconst_null
      // 09f: areturn
      // 0a0: ldc2_w -9184144220986301737
      // 0a3: lload 10
      // 0a5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 13
      // 0ad: dload 0
      // 0ae: dload 2
      // 0af: dload 4
      // 0b1: ldc2_w -9172040341373652555
      // 0b4: lload 10
      // 0b6: invokedynamic Ð (Ljava/lang/Object;DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w 1.0E-7
      // 0be: dcmpg
      // 0bf: ifge 0cf
      // 0c2: aconst_null
      // 0c3: areturn
      // 0c4: ldc2_w -9184144220986301737
      // 0c7: lload 10
      // 0c9: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 6
      // 0d1: ldc2_w -9172101945818530416
      // 0d4: lload 10
      // 0d6: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ldc2_w -9171094761120926150
      // 0de: lload 10
      // 0e0: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 7
      // 0e7: aload 8
      // 0e9: ldc2_w -9173003877808726874
      // 0ec: lload 10
      // 0ee: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: dup
      // 0f4: astore 8
      // 0f6: iload 12
      // 0f8: ifne 125
      // 0fb: ldc2_w -9183496179507812567
      // 0fe: lload 10
      // 100: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ifeq 123
      // 108: goto 116
      // 10b: ldc2_w -9184144220986301737
      // 10e: lload 10
      // 110: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aconst_null
      // 117: areturn
      // 118: ldc2_w -9184144220986301737
      // 11b: lload 10
      // 11d: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 8
      // 125: new net/minecraft/class_243
      // 128: dup
      // 129: dload 0
      // 12a: dload 2
      // 12b: dload 4
      // 12d: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 130: aload 13
      // 132: aload 7
      // 134: ldc2_w -9170767276720161830
      // 137: lload 10
      // 139: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: areturn
   }

   private static float ǽ(class_243 param0, class_1309 param1, boolean param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 24215533256733
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -4477156117477865197
      // 00c: lload 4
      // 00e: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 6
      // 015: aload 0
      // 016: astore 9
      // 018: aload 1
      // 019: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 01c: ldc2_w -4476191424976268636
      // 01f: lload 4
      // 021: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_4048; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 1
      // 027: iload 3
      // 028: ldc2_w -4473591676697172859
      // 02b: lload 4
      // 02d: invokedynamic Ó (Ljava/lang/Object;IJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w -4476706193485026879
      // 035: lload 4
      // 037: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: dup
      // 03d: astore 3
      // 03e: ldc2_w -4476431616992998100
      // 041: lload 4
      // 043: invokedynamic Ó (Ljava/lang/Object;JJ)[D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: dup
      // 049: astore 7
      // 04b: arraylength
      // 04c: ifne 05c
      // 04f: fconst_0
      // 050: freturn
      // 051: ldc2_w -4479599470358371447
      // 054: lload 4
      // 056: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 1
      // 05d: ldc2_w -4476356529742146351
      // 060: lload 4
      // 062: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_3726; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: astore 1
      // 068: bipush 5
      // 069: bipush 3
      // 06a: ishr
      // 06b: bipush 1
      // 06c: dup
      // 06d: pop2
      // 06e: istore 8
      // 070: bipush 2
      // 071: bipush 5
      // 072: iand
      // 073: bipush 1
      // 074: dup
      // 075: pop2
      // 076: dup
      // 077: istore 0
      // 078: aload 7
      // 07a: arraylength
      // 07b: if_icmpge 109
      // 07e: aload 7
      // 080: iload 0
      // 081: daload
      // 082: aload 3
      // 083: ldc2_w -4480959065259493923
      // 086: lload 4
      // 088: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: dadd
      // 08e: aload 7
      // 090: iload 0
      // 091: bipush 5
      // 092: bipush 2
      // 093: ishr
      // 094: dup
      // 095: dup
      // 096: pop2
      // 097: iadd
      // 098: daload
      // 099: aload 3
      // 09a: ldc2_w -4473685468628656442
      // 09d: lload 4
      // 09f: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: dadd
      // 0a5: aload 7
      // 0a7: iload 0
      // 0a8: bipush 2
      // 0a9: bipush 1
      // 0aa: dup
      // 0ab: pop2
      // 0ac: iadd
      // 0ad: daload
      // 0ae: aload 3
      // 0af: ldc2_w -4477931802126842820
      // 0b2: lload 4
      // 0b4: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: dadd
      // 0ba: aload 9
      // 0bc: aload 1
      // 0bd: iload 2
      // 0be: ldc2_w -4479639634297284669
      // 0c1: lload 4
      // 0c3: invokedynamic Ó (DDDLjava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: iload 6
      // 0ca: ifne 114
      // 0cd: goto 0db
      // 0d0: ldc2_w -4479599470358371447
      // 0d3: lload 4
      // 0d5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: iload 6
      // 0dd: ifne 106
      // 0e0: goto 0ee
      // 0e3: ldc2_w -4479599470358371447
      // 0e6: lload 4
      // 0e8: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: ifeq 102
      // 0f1: goto 0ff
      // 0f4: ldc2_w -4479599470358371447
      // 0f7: lload 4
      // 0f9: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: iinc 8 1
      // 102: iinc 0 3
      // 105: iload 0
      // 106: goto 078
      // 109: aload 7
      // 10b: arraylength
      // 10c: bipush 3
      // 10d: bipush 1
      // 10e: dup
      // 10f: pop2
      // 110: idiv
      // 111: istore 0
      // 112: iload 8
      // 114: i2f
      // 115: iload 0
      // 116: i2f
      // 117: fdiv
      // 118: freturn
   }

   static {
      long var11 = a ^ 112597586146890L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "É¥<¿³\u0098Hãc\u009d\u009cO\u0018v\f\u001b\u0006\u007fF·Üñ¢o";
      int var5 = "É¥<¿³\u0098Hãc\u009d\u009cO\u0018v\f\u001b\u0006\u007fF·Üñ¢o".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = ((long)var10[0] & 255L) << 56
               | ((long)var10[1] & 255L) << 48
               | ((long)var10[2] & 255L) << 40
               | ((long)var10[3] & 255L) << 32
               | ((long)var10[4] & 255L) << 24
               | ((long)var10[5] & 255L) << 16
               | ((long)var10[6] & 255L) << 8
               | (long)var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[5];
                     à = b<"Ð">(
                        (IMixinDamageSources)b<"Ð">(b<"¤">(b<"î">(4017014020168583833L, var11), 4012936999006126387L, var11), 4003459357919620084L, var11),
                        b<"î">(4016030604846504126L, var11),
                        null,
                        b<"¤">(b<"î">(4017014020168583833L, var11), 4015820149129091161L, var11),
                        4016361534225625380L,
                        var11
                     );
                     ĳ = new Int2ObjectOpenHashMap();
                     ƍ = b<"Ó">(C_607CFE::new, 4016215444402480727L, var11);
                     ɻ = new Long2ObjectArrayMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "JÈ\u001dS\u0083=Ð\u00ad\u0089?Ör'å\u0015q";
                  var5 = "JÈ\u001dS\u0083=Ð\u00ad\u0089?Ör'å\u0015q".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   public static class_2338[] ȱ(class_2338 param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 68324220121836
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8296091717808303169
      // 00b: lload 2
      // 00c: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w 8293682987307421247
      // 019: lload 2
      // 01a: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w 8292966103677207957
      // 022: lload 2
      // 023: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 5
      // 02a: ldc2_w 8299125863343454370
      // 02d: lload 2
      // 02e: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: dup
      // 034: astore 0
      // 035: ldc2_w 8298602208532837791
      // 038: lload 2
      // 039: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: iload 4
      // 040: ifeq 0bf
      // 043: ifne 0be
      // 046: goto 053
      // 049: ldc2_w 8296875306403123576
      // 04c: lload 2
      // 04d: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 0
      // 054: ldc2_w 8295766453514303805
      // 057: lload 2
      // 058: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: instanceof net/minecraft/class_4739
      // 060: iload 4
      // 062: ifeq 09c
      // 065: goto 072
      // 068: ldc2_w 8296875306403123576
      // 06b: lload 2
      // 06c: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: ifne 0b1
      // 075: goto 082
      // 078: ldc2_w 8296875306403123576
      // 07b: lload 2
      // 07c: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: ldc2_w 8295766453514303805
      // 086: lload 2
      // 087: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: instanceof net/minecraft/class_2484
      // 08f: goto 09c
      // 092: ldc2_w 8296875306403123576
      // 095: lload 2
      // 096: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: iload 4
      // 09e: ifeq 0bf
      // 0a1: ifeq 0be
      // 0a4: goto 0b1
      // 0a7: ldc2_w 8296875306403123576
      // 0aa: lload 2
      // 0ab: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 5
      // 0b3: ldc2_w 8299618657772188419
      // 0b6: lload 2
      // 0b7: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: astore 5
      // 0be: iload 1
      // 0bf: iload 4
      // 0c1: ifeq 185
      // 0c4: ifeq 181
      // 0c7: goto 0d4
      // 0ca: ldc2_w 8296875306403123576
      // 0cd: lload 2
      // 0ce: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: bipush 5
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: anewarray 73
      // 0db: bipush 1
      // 0dc: dup
      // 0dd: pop2
      // 0de: dup
      // 0df: bipush 2
      // 0e0: bipush 5
      // 0e1: iand
      // 0e2: bipush 1
      // 0e3: dup
      // 0e4: pop2
      // 0e5: aload 5
      // 0e7: aastore
      // 0e8: dup
      // 0e9: bipush 3
      // 0ea: bipush 5
      // 0eb: iand
      // 0ec: dup
      // 0ed: dup
      // 0ee: pop2
      // 0ef: aload 5
      // 0f1: ldc2_w 8298347243510000738
      // 0f4: lload 2
      // 0f5: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w 8293892175689223927
      // 0fd: lload 2
      // 0fe: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w 8298807560742582121
      // 106: lload 2
      // 107: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aastore
      // 10d: dup
      // 10e: bipush 2
      // 10f: bipush 1
      // 110: dup
      // 111: pop2
      // 112: aload 5
      // 114: ldc2_w 8296421436697878989
      // 117: lload 2
      // 118: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w 8293892175689223927
      // 120: lload 2
      // 121: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w 8298807560742582121
      // 129: lload 2
      // 12a: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aastore
      // 130: dup
      // 131: bipush 3
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: aload 5
      // 137: ldc2_w 8299810825301895165
      // 13a: lload 2
      // 13b: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w 8293892175689223927
      // 143: lload 2
      // 144: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w 8298807560742582121
      // 14c: lload 2
      // 14d: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aastore
      // 153: dup
      // 154: bipush 4
      // 155: bipush 1
      // 156: dup
      // 157: pop2
      // 158: aload 5
      // 15a: ldc2_w 8298163121049129697
      // 15d: lload 2
      // 15e: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w 8293892175689223927
      // 166: lload 2
      // 167: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w 8298807560742582121
      // 16f: lload 2
      // 170: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aastore
      // 176: areturn
      // 177: ldc2_w 8296875306403123576
      // 17a: lload 2
      // 17b: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: bipush 4
      // 182: bipush 1
      // 183: dup
      // 184: pop2
      // 185: anewarray 73
      // 188: bipush 1
      // 189: dup
      // 18a: pop2
      // 18b: dup
      // 18c: bipush 3
      // 18d: bipush 4
      // 18e: iand
      // 18f: bipush 1
      // 190: dup
      // 191: pop2
      // 192: aload 5
      // 194: ldc2_w 8298347243510000738
      // 197: lload 2
      // 198: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w 8293892175689223927
      // 1a0: lload 2
      // 1a1: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w 8298807560742582121
      // 1a9: lload 2
      // 1aa: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aastore
      // 1b0: dup
      // 1b1: bipush 3
      // 1b2: bipush 1
      // 1b3: ishr
      // 1b4: dup
      // 1b5: dup
      // 1b6: pop2
      // 1b7: aload 5
      // 1b9: ldc2_w 8296421436697878989
      // 1bc: lload 2
      // 1bd: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w 8293892175689223927
      // 1c5: lload 2
      // 1c6: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w 8298807560742582121
      // 1ce: lload 2
      // 1cf: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aastore
      // 1d5: dup
      // 1d6: bipush 2
      // 1d7: bipush 1
      // 1d8: dup
      // 1d9: pop2
      // 1da: aload 5
      // 1dc: ldc2_w 8299810825301895165
      // 1df: lload 2
      // 1e0: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ldc2_w 8293892175689223927
      // 1e8: lload 2
      // 1e9: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: ldc2_w 8298807560742582121
      // 1f1: lload 2
      // 1f2: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: aastore
      // 1f8: dup
      // 1f9: bipush 3
      // 1fa: bipush 1
      // 1fb: dup
      // 1fc: pop2
      // 1fd: aload 5
      // 1ff: ldc2_w 8298163121049129697
      // 202: lload 2
      // 203: invokedynamic î (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ldc2_w 8293892175689223927
      // 20b: lload 2
      // 20c: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w 8298807560742582121
      // 214: lload 2
      // 215: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aastore
      // 21b: ldc2_w 8291484149497260072
      // 21e: lload 2
      // 21f: invokedynamic Ó (JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ifne 242
      // 227: iinc 4 1
      // 22a: iload 4
      // 22c: ldc2_w 8294219141662430978
      // 22f: lload 2
      // 230: invokedynamic Ó (IJJ)V bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: goto 242
      // 238: ldc2_w 8296875306403123576
      // 23b: lload 2
      // 23c: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: athrow
      // 242: areturn
   }

   public static float Ս(class_243 param0, float param1, class_1282 param2, class_1309 param3, boolean param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 85086383510555
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -3036647294953071339
      // 00c: lload 6
      // 00e: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: fload 1
      // 017: fstore 0
      // 018: astore 1
      // 019: aload 3
      // 01a: instanceof net/minecraft/class_1657
      // 01d: iload 8
      // 01f: ifne 06b
      // 022: ifeq 067
      // 025: goto 033
      // 028: ldc2_w -3039050823537854577
      // 02b: lload 6
      // 02d: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 3
      // 034: checkcast net/minecraft/class_1657
      // 037: dup
      // 038: astore 9
      // 03a: ldc2_w -3034574398084701244
      // 03d: lload 6
      // 03f: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: iload 8
      // 046: ifne 06b
      // 049: ifeq 067
      // 04c: goto 05a
      // 04f: ldc2_w -3039050823537854577
      // 052: lload 6
      // 054: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: fconst_0
      // 05b: freturn
      // 05c: ldc2_w -3039050823537854577
      // 05f: lload 6
      // 061: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 3
      // 068: instanceof net/minecraft/class_7260
      // 06b: iload 8
      // 06d: ifne 0bb
      // 070: ifeq 0a9
      // 073: goto 081
      // 076: ldc2_w -3039050823537854577
      // 079: lload 6
      // 07b: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 3
      // 082: checkcast net/minecraft/class_7260
      // 085: dup
      // 086: astore 9
      // 088: aconst_null
      // 089: ldc2_w -3032797625058103326
      // 08c: lload 6
      // 08e: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: iload 8
      // 095: ifne 0bb
      // 098: ifne 0be
      // 09b: goto 0a9
      // 09e: ldc2_w -3039050823537854577
      // 0a1: lload 6
      // 0a3: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 3
      // 0aa: instanceof net/minecraft/class_1531
      // 0ad: goto 0bb
      // 0b0: ldc2_w -3039050823537854577
      // 0b3: lload 6
      // 0b5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: ifeq 0cb
      // 0be: fconst_0
      // 0bf: freturn
      // 0c0: ldc2_w -3039050823537854577
      // 0c3: lload 6
      // 0c5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: fload 0
      // 0cc: fconst_2
      // 0cd: fmul
      // 0ce: fstore 9
      // 0d0: aload 1
      // 0d1: aload 3
      // 0d2: ldc2_w -3033057871672246053
      // 0d5: lload 6
      // 0d7: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w -3033007860415469028
      // 0df: lload 6
      // 0e1: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: fload 9
      // 0e8: dup
      // 0e9: fmul
      // 0ea: f2d
      // 0eb: dcmpl
      // 0ec: ifle 0fc
      // 0ef: fconst_0
      // 0f0: freturn
      // 0f1: ldc2_w -3039050823537854577
      // 0f4: lload 6
      // 0f6: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 3
      // 0fd: dup
      // 0fe: iload 5
      // 100: ldc2_w -3031829135988477821
      // 103: lload 6
      // 105: invokedynamic Ó (Ljava/lang/Object;IJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: aload 1
      // 10b: ldc2_w -3033007860415469028
      // 10e: lload 6
      // 110: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w -3033296848185354058
      // 118: lload 6
      // 11a: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: fload 9
      // 121: f2d
      // 122: ddiv
      // 123: dstore 10
      // 125: dconst_1
      // 126: dload 10
      // 128: dsub
      // 129: aload 1
      // 12a: aload 3
      // 12b: iload 4
      // 12d: iload 5
      // 12f: ldc2_w -3031894334363175912
      // 132: lload 6
      // 134: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;ZIJJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: f2d
      // 13a: dmul
      // 13b: dup2
      // 13c: dstore 10
      // 13e: dup2
      // 13f: dmul
      // 140: dload 10
      // 142: dadd
      // 143: ldc2_w 2.0
      // 146: ddiv
      // 147: ldc2_w 7.0
      // 14a: dmul
      // 14b: fload 9
      // 14d: f2d
      // 14e: dmul
      // 14f: dconst_1
      // 150: dadd
      // 151: d2i
      // 152: i2f
      // 153: fstore 0
      // 154: instanceof net/minecraft/class_1657
      // 157: iload 8
      // 159: ifne 27a
      // 15c: ifeq 265
      // 15f: goto 16d
      // 162: ldc2_w -3039050823537854577
      // 165: lload 6
      // 167: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 2
      // 16e: ldc2_w -3038441301573896891
      // 171: lload 6
      // 173: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: iload 8
      // 17a: ifne 242
      // 17d: goto 18b
      // 180: ldc2_w -3039050823537854577
      // 183: lload 6
      // 185: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: ifeq 23f
      // 18e: goto 19c
      // 191: ldc2_w -3039050823537854577
      // 194: lload 6
      // 196: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: ldc2_w -3032297138688733893
      // 19f: lload 6
      // 1a1: invokedynamic î (JJ)[I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w -3031371160746170168
      // 1a9: lload 6
      // 1ab: invokedynamic î (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w -3034867618558401694
      // 1b3: lload 6
      // 1b5: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w -3035817300284072711
      // 1bd: lload 6
      // 1bf: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_1267; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w -3039327581441109489
      // 1c7: lload 6
      // 1c9: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: iaload
      // 1cf: tableswitch 40 1 4 61 84 104 104
      // 1ec: ldc2_w -3039050823537854577
      // 1ef: lload 6
      // 1f1: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: new java/lang/MatchException
      // 1fa: dup
      // 1fb: aconst_null
      // 1fc: dup
      // 1fd: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 200: athrow
      // 201: ldc2_w -3039050823537854577
      // 204: lload 6
      // 206: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: fload 0
      // 20d: bipush 0
      // 20e: ifne 229
      // 211: fconst_2
      // 212: fdiv
      // 213: fconst_1
      // 214: fadd
      // 215: fload 0
      // 216: ldc2_w -3037666500679111967
      // 219: lload 6
      // 21b: invokedynamic Ó (FFJJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: goto 23e
      // 223: fload 0
      // 224: iload 8
      // 226: ifeq 23e
      // 229: goto 20d
      // 22c: ldc2_w -3039050823537854577
      // 22f: lload 6
      // 231: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: athrow
      // 237: fload 0
      // 238: ldc_w 3.0
      // 23b: fmul
      // 23c: fconst_2
      // 23d: fdiv
      // 23e: fstore 0
      // 23f: fload 0
      // 240: fconst_0
      // 241: fcmpl
      // 242: iload 8
      // 244: ifne 27a
      // 247: ifne 265
      // 24a: goto 258
      // 24d: ldc2_w -3039050823537854577
      // 250: lload 6
      // 252: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: fconst_0
      // 259: freturn
      // 25a: ldc2_w -3039050823537854577
      // 25d: lload 6
      // 25f: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: aload 2
      // 266: ldc2_w -3034059056277209551
      // 269: lload 6
      // 26b: invokedynamic î (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ldc2_w -3034501254181263685
      // 273: lload 6
      // 275: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: iload 8
      // 27c: ifne 2d5
      // 27f: ifne 2c0
      // 282: goto 290
      // 285: ldc2_w -3039050823537854577
      // 288: lload 6
      // 28a: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: fload 0
      // 291: aload 2
      // 292: aload 3
      // 293: dup_x2
      // 294: ldc2_w -3037404936530874578
      // 297: lload 6
      // 299: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: i2f
      // 29f: aload 3
      // 2a0: ldc2_w -3036997247556331029
      // 2a3: lload 6
      // 2a5: invokedynamic î (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w -3039422366820337610
      // 2ad: lload 6
      // 2af: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: d2f
      // 2b5: ldc2_w -3034402588835837593
      // 2b8: lload 6
      // 2ba: invokedynamic Ó (Ljava/lang/Object;FLjava/lang/Object;FFJJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: fstore 0
      // 2c0: aload 2
      // 2c1: ldc2_w -3037493252848403266
      // 2c4: lload 6
      // 2c6: invokedynamic î (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ldc2_w -3034501254181263685
      // 2ce: lload 6
      // 2d0: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: iload 8
      // 2d7: ifne 30e
      // 2da: ifne 429
      // 2dd: goto 2eb
      // 2e0: ldc2_w -3039050823537854577
      // 2e3: lload 6
      // 2e5: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: athrow
      // 2eb: aload 3
      // 2ec: ldc2_w -3035649477604129870
      // 2ef: lload 6
      // 2f1: invokedynamic î (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ldc2_w -3038767806833347694
      // 2f9: lload 6
      // 2fb: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: goto 30e
      // 303: ldc2_w -3039050823537854577
      // 306: lload 6
      // 308: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: iload 8
      // 310: ifne 3b0
      // 313: ifeq 3ad
      // 316: goto 324
      // 319: ldc2_w -3039050823537854577
      // 31c: lload 6
      // 31e: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: athrow
      // 324: aload 2
      // 325: ldc2_w -3036759030496025388
      // 328: lload 6
      // 32a: invokedynamic î (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: ldc2_w -3034501254181263685
      // 332: lload 6
      // 334: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: iload 8
      // 33b: ifne 3b0
      // 33e: goto 34c
      // 341: ldc2_w -3039050823537854577
      // 344: lload 6
      // 346: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: ifne 3ad
      // 34f: goto 35d
      // 352: ldc2_w -3039050823537854577
      // 355: lload 6
      // 357: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: athrow
      // 35d: fload 0
      // 35e: sipush 31974
      // 361: ldc2_w 2448869742067455410
      // 364: lload 6
      // 366: lxor
      // 367: invokedynamic n (IJ)I bsm=org/rusherhack/client/C_38E9C6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: bipush 1
      // 36d: dup
      // 36e: pop2
      // 36f: aload 3
      // 370: ldc2_w -3035649477604129870
      // 373: lload 6
      // 375: invokedynamic î (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: ldc2_w -3035401435723196338
      // 37d: lload 6
      // 37f: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ldc2_w -3035861953678192558
      // 387: lload 6
      // 389: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: bipush 2
      // 38f: bipush 3
      // 390: ixor
      // 391: dup
      // 392: dup
      // 393: pop2
      // 394: iadd
      // 395: bipush 5
      // 396: bipush 1
      // 397: dup
      // 398: pop2
      // 399: imul
      // 39a: isub
      // 39b: i2f
      // 39c: fmul
      // 39d: ldc_w 25.0
      // 3a0: fdiv
      // 3a1: fconst_0
      // 3a2: ldc2_w -3036120441249249662
      // 3a5: lload 6
      // 3a7: invokedynamic Ó (FFJJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: fstore 0
      // 3ad: fload 0
      // 3ae: fconst_0
      // 3af: fcmpg
      // 3b0: iload 8
      // 3b2: ifne 3e8
      // 3b5: ifgt 3d3
      // 3b8: goto 3c6
      // 3bb: ldc2_w -3039050823537854577
      // 3be: lload 6
      // 3c0: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c5: athrow
      // 3c6: fconst_0
      // 3c7: freturn
      // 3c8: ldc2_w -3039050823537854577
      // 3cb: lload 6
      // 3cd: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: athrow
      // 3d3: aload 2
      // 3d4: ldc2_w -3034949892646834797
      // 3d7: lload 6
      // 3d9: invokedynamic î (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: ldc2_w -3034501254181263685
      // 3e1: lload 6
      // 3e3: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: ifne 429
      // 3eb: aload 3
      // 3ec: aload 2
      // 3ed: ldc2_w -3032166656141866295
      // 3f0: lload 6
      // 3f2: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: dup
      // 3f8: fstore 2
      // 3f9: fconst_0
      // 3fa: iload 8
      // 3fc: ifne 42b
      // 3ff: fcmpl
      // 400: ifle 429
      // 403: goto 411
      // 406: ldc2_w -3039050823537854577
      // 409: lload 6
      // 40b: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: athrow
      // 411: fload 0
      // 412: fload 2
      // 413: ldc2_w -3035207421528239539
      // 416: lload 6
      // 418: invokedynamic Ó (FFJJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: freturn
      // 41e: ldc2_w -3039050823537854577
      // 421: lload 6
      // 423: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: athrow
      // 429: fload 0
      // 42a: fconst_0
      // 42b: ldc2_w -3036120441249249662
      // 42e: lload 6
      // 430: invokedynamic Ó (FFJJ)F bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: freturn
   }

   public static double[] ʸ(class_238 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_38E9C6.a J
      // 003: ldc2_w 75143938643300
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 11
      // 00b: ldc2_w -3124195861202674582
      // 00e: lload 1
      // 00f: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 11
      // 016: ldc2_w -3122897618294595420
      // 019: lload 1
      // 01a: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: dneg
      // 020: aload 11
      // 022: dup_x2
      // 023: ldc2_w -3129134685841994817
      // 026: lload 1
      // 027: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: dneg
      // 02d: aload 11
      // 02f: ldc2_w -3124826814044106427
      // 032: lload 1
      // 033: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: dneg
      // 039: ldc2_w -3127073350453087241
      // 03c: lload 1
      // 03d: invokedynamic Ð (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: dup
      // 043: astore 11
      // 045: ldc2_w -3127636863003655032
      // 048: lload 1
      // 049: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 11
      // 050: ldc2_w -3122897618294595420
      // 053: lload 1
      // 054: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: dsub
      // 05a: ldc2_w 2.0
      // 05d: dmul
      // 05e: dconst_1
      // 05f: dup2_x2
      // 060: dadd
      // 061: ddiv
      // 062: dstore 4
      // 064: istore 3
      // 065: aload 11
      // 067: ldc2_w -3127130174290915325
      // 06a: lload 1
      // 06b: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: aload 11
      // 072: ldc2_w -3129134685841994817
      // 075: lload 1
      // 076: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: dsub
      // 07c: ldc2_w 2.0
      // 07f: dmul
      // 080: dconst_1
      // 081: dup2_x2
      // 082: dadd
      // 083: ddiv
      // 084: dstore 6
      // 086: aload 11
      // 088: ldc2_w -3121677126100648008
      // 08b: lload 1
      // 08c: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 11
      // 093: ldc2_w -3124826814044106427
      // 096: lload 1
      // 097: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: dsub
      // 09d: ldc2_w 2.0
      // 0a0: dmul
      // 0a1: dconst_1
      // 0a2: dup2_x2
      // 0a3: dadd
      // 0a4: ddiv
      // 0a5: dstore 8
      // 0a7: dload 4
      // 0a9: dconst_0
      // 0aa: dcmpg
      // 0ab: iload 3
      // 0ac: ifne 11a
      // 0af: iflt 109
      // 0b2: goto 0bf
      // 0b5: ldc2_w -3122095883843930384
      // 0b8: lload 1
      // 0b9: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: dload 6
      // 0c1: dconst_0
      // 0c2: dcmpg
      // 0c3: iload 3
      // 0c4: ifne 11a
      // 0c7: goto 0d4
      // 0ca: ldc2_w -3122095883843930384
      // 0cd: lload 1
      // 0ce: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: iflt 109
      // 0d7: goto 0e4
      // 0da: ldc2_w -3122095883843930384
      // 0dd: lload 1
      // 0de: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: dload 8
      // 0e6: dconst_0
      // 0e7: dcmpg
      // 0e8: iload 3
      // 0e9: ifne 12b
      // 0ec: goto 0f9
      // 0ef: ldc2_w -3122095883843930384
      // 0f2: lload 1
      // 0f3: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: ifge 120
      // 0fc: goto 109
      // 0ff: ldc2_w -3122095883843930384
      // 102: lload 1
      // 103: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: bipush 0
      // 10a: bipush 1
      // 10b: dup
      // 10c: pop2
      // 10d: goto 11a
      // 110: ldc2_w -3122095883843930384
      // 113: lload 1
      // 114: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: newarray 7
      // 11c: bipush 1
      // 11d: dup
      // 11e: pop2
      // 11f: areturn
      // 120: aload 11
      // 122: ldc2_w -3125623507502120946
      // 125: lload 1
      // 126: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: istore 10
      // 12d: ldc2_w -3129051517462022765
      // 130: lload 1
      // 131: invokedynamic î (JJ)Lit/unimi/dsi/fastutil/ints/Int2ObjectMap; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: iload 10
      // 138: ldc2_w -3128663149298988555
      // 13b: lload 1
      // 13c: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: checkcast [D
      // 144: dup
      // 145: astore 0
      // 146: iload 3
      // 147: ifne 15b
      // 14a: ifnull 15c
      // 14d: goto 15a
      // 150: ldc2_w -3122095883843930384
      // 153: lload 1
      // 154: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 0
      // 15b: areturn
      // 15c: dconst_1
      // 15d: dup2
      // 15e: dload 4
      // 160: ddiv
      // 161: ldc2_w -3126794104278676106
      // 164: lload 1
      // 165: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: dload 4
      // 16c: dmul
      // 16d: dsub
      // 16e: ldc2_w 2.0
      // 171: ddiv
      // 172: dstore 12
      // 174: dconst_1
      // 175: dup2
      // 176: dload 8
      // 178: ddiv
      // 179: ldc2_w -3126794104278676106
      // 17c: lload 1
      // 17d: invokedynamic Ó (DJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: dload 8
      // 184: dmul
      // 185: dsub
      // 186: ldc2_w 2.0
      // 189: ddiv
      // 18a: dstore 14
      // 18c: new it/unimi/dsi/fastutil/doubles/DoubleArrayList
      // 18f: dup
      // 190: invokespecial it/unimi/dsi/fastutil/doubles/DoubleArrayList.<init> ()V
      // 193: astore 0
      // 194: dconst_0
      // 195: dup2
      // 196: dstore 16
      // 198: dconst_1
      // 199: dcmpg
      // 19a: ifgt 278
      // 19d: dload 16
      // 19f: aload 11
      // 1a1: ldc2_w -3122897618294595420
      // 1a4: lload 1
      // 1a5: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 11
      // 1ac: ldc2_w -3127636863003655032
      // 1af: lload 1
      // 1b0: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ldc2_w -3123427330036002990
      // 1b8: lload 1
      // 1b9: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: dload 12
      // 1c0: dadd
      // 1c1: dstore 18
      // 1c3: dconst_0
      // 1c4: dup2
      // 1c5: dstore 20
      // 1c7: dconst_1
      // 1c8: dcmpg
      // 1c9: ifgt 26d
      // 1cc: dload 20
      // 1ce: aload 11
      // 1d0: ldc2_w -3129134685841994817
      // 1d3: lload 1
      // 1d4: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: aload 11
      // 1db: ldc2_w -3127130174290915325
      // 1de: lload 1
      // 1df: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w -3123427330036002990
      // 1e7: lload 1
      // 1e8: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: dstore 22
      // 1ef: dconst_0
      // 1f0: dup2
      // 1f1: iload 3
      // 1f2: ifne 273
      // 1f5: dstore 24
      // 1f7: dconst_1
      // 1f8: dcmpg
      // 1f9: ifgt 262
      // 1fc: dload 24
      // 1fe: aload 11
      // 200: ldc2_w -3124826814044106427
      // 203: lload 1
      // 204: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: aload 11
      // 20b: ldc2_w -3121677126100648008
      // 20e: lload 1
      // 20f: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc2_w -3123427330036002990
      // 217: lload 1
      // 218: invokedynamic Ó (DDDJJ)D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: dload 14
      // 21f: dadd
      // 220: dstore 26
      // 222: aload 0
      // 223: dload 18
      // 225: ldc2_w -3124155551837177048
      // 228: lload 1
      // 229: invokedynamic Ð (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: aload 0
      // 22f: dload 22
      // 231: ldc2_w -3124155551837177048
      // 234: lload 1
      // 235: invokedynamic Ð (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: aload 0
      // 23b: dload 26
      // 23d: ldc2_w -3124155551837177048
      // 240: lload 1
      // 241: invokedynamic Ð (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: dload 24
      // 248: dload 8
      // 24a: dadd
      // 24b: dstore 24
      // 24d: pop
      // 24e: pop2
      // 24f: dload 24
      // 251: iload 3
      // 252: ifne 26a
      // 255: goto 1f7
      // 258: ldc2_w -3122095883843930384
      // 25b: lload 1
      // 25c: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: dload 20
      // 264: dload 6
      // 266: dadd
      // 267: dup2
      // 268: dstore 20
      // 26a: goto 1c7
      // 26d: dload 16
      // 26f: dload 4
      // 271: dadd
      // 272: dup2
      // 273: dstore 16
      // 275: goto 198
      // 278: aload 0
      // 279: ldc2_w -3122791851591317528
      // 27c: lload 1
      // 27d: invokedynamic Ð (Ljava/lang/Object;JJ)[D bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: astore 16
      // 284: ldc2_w -3129051517462022765
      // 287: lload 1
      // 288: invokedynamic î (JJ)Lit/unimi/dsi/fastutil/ints/Int2ObjectMap; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: iload 10
      // 28f: aload 16
      // 291: ldc2_w -3124898104141032040
      // 294: lload 1
      // 295: invokedynamic Ð (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: pop
      // 29b: aload 16
      // 29d: areturn
   }

   public static float ÿ(class_2338 var0, class_1309 var1, boolean var2, int var3) {
      long var4 = a ^ 53120489313630L;
      return b<"Ó">(b<"Ó">(var0, 1.0, -7736057829049935893L, var4), 6.0F, b<"î">(-7737215874025815533L, var4), var1, var2, var3, -7739656360045854820L, var4);
   }

   public static void ք(class_2338 param0, class_2680 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_38E9C6.a J
      // 03: ldc2_w 11025117685678
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1845465037458523901
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)I bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 72
      // 1d: ifnonnull 55
      // 20: goto 2d
      // 23: ldc2_w -1844690219346312134
      // 26: lload 2
      // 27: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: ldc2_w -1847712346155825042
      // 30: lload 2
      // 31: invokedynamic î (JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectMap; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 1
      // 37: ldc2_w -1849775169074817837
      // 3a: lload 2
      // 3b: invokedynamic Ð (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w -1847231785469479269
      // 43: lload 2
      // 44: invokedynamic Ð (Ljava/lang/Object;JJJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: pop
      // 4a: return
      // 4b: ldc2_w -1844690219346312134
      // 4e: lload 2
      // 4f: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: ldc2_w -1847712346155825042
      // 58: lload 2
      // 59: invokedynamic î (JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectMap; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: aload 1
      // 5f: ldc2_w -1849775169074817837
      // 62: lload 2
      // 63: invokedynamic Ð (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 0
      // 69: ldc2_w -1845759913260981086
      // 6c: lload 2
      // 6d: invokedynamic Ð (Ljava/lang/Object;JLjava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_38E9C6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: pop
      // 73: return
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15511;
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/C_38E9C6", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/C_38E9C6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 33;
               case 2 -> 24;
               case 3 -> 56;
               case 4 -> 53;
               case 5 -> 40;
               case 6 -> 49;
               case 7 -> 3;
               case 8 -> 1;
               case 9 -> 41;
               case 10 -> 16;
               case 11 -> 27;
               case 12 -> 39;
               case 13 -> 14;
               case 14 -> 59;
               case 15 -> 62;
               case 16 -> 44;
               case 17 -> 11;
               case 18 -> 34;
               case 19 -> 23;
               case 20 -> 5;
               case 21 -> 60;
               case 22 -> 48;
               case 23 -> 8;
               case 24 -> 36;
               case 25 -> 32;
               case 26 -> 54;
               case 27 -> 18;
               case 28 -> 2;
               case 29 -> 19;
               case 30 -> 17;
               case 31 -> 57;
               case 32 -> 45;
               case 33 -> 10;
               case 34 -> 43;
               case 35 -> 26;
               case 36 -> 46;
               case 37 -> 35;
               case 38 -> 30;
               case 39 -> 52;
               case 40 -> 61;
               case 41 -> 25;
               case 42 -> 6;
               case 43 -> 20;
               case 44 -> 50;
               case 45 -> 63;
               case 46 -> 15;
               case 47 -> 55;
               case 48 -> 7;
               case 49 -> 9;
               case 50 -> 37;
               case 51 -> 38;
               case 52 -> 4;
               case 53 -> 13;
               case 54 -> 0;
               case 55 -> 58;
               case 56 -> 21;
               case 57 -> 31;
               case 58 -> 12;
               case 59 -> 51;
               case 60 -> 47;
               case 61 -> 29;
               case 62 -> 42;
               default -> 22;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      e[0] = "<\u000fS_oG \u0015Q\u0003uS0\u0016\u001a\u0012q[6\u0013@_ԣ";
      e[1] = "\n*\u0015pFM\u000e7\u0015a[MM8Zv\\Q\u00177W+AJ\u0017-\u0015LFPQ\u0011YoMG\u0017\u0013Zu";
      e[2] = "\bo\u001c/\u0001E\fr\u001c>\u001cEO}S)\u001bY\u0015r^t\u000bC\u0014y^?\u001c\u0002%tG8\u0003I-rA.";
      e[3] = "R`";
      e[4] = "I}_t\u000bWI}H(\u0007XS6H6\u0007MTG\u0019i^";
      e[5] = double.class;
      f[5] = "java/lang/Double";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = ".eXH&22\u007fZ\u0014<&\"|\u0011\u00058.$yKHВ";
      e[8] = int.class;
      f[8] = "java/lang/Integer";
      e[9] = ">Kx[=U5Di\u0014\\[>OmN";
      e[10] = "Q9,5t\u0019Q9;ix\u0016Kr;wx\u0003L\u0003k.*B";
      e[11] = "VC\u001d0aR]L\f\u007f\u0002_HA\u0003\u00147]YR\u001f8 P";
      e[12] = "v*\f5qN}%\u001dz\u0012Ch#";
      e[13] = "\u001a%j\\6\u0011\u001a%}\u0000:\u001e\u0000n}\u001e:\u000b\u0007\u001f/AkA";
      e[14] = " \u0010nJc3 \u0010y\u0016o<:[y\bo)=*,\\6j";
      e[15] = "FxTQqUFxC\r}Z\\3C\u0013}O[B\u0011M%\u000f";
      e[16] = "t9j[OJt9}\u0007CEnr}\u0019CPi\u0003/G\u001a\u0013";
      e[17] = float.class;
      f[17] = "java/lang/Float";
      e[18] = "\u0011\u001aWusQ\u0011\u001a@)\u007f^\u000bQ@7\u007fK\f \u0012i(\u000f";
      e[19] = ",XDl$Y,XS0(V6\u0013S.(C1b\u0003sy";
      e[20] = "GG^#9_GGI\u007f5P]\fIa5EZ}\u001c>l";
      e[21] = " oGd\u0005W oP8\tX:$P&\tM=U\u000b{X\r";
      e[22] = "q3E1`sq3Rml|kxRslil\t\u0007';(";
      e[23] = "v\u000eO\u0012\u001fxv\u000eXN\u0013wlEXP\u0013bk4\n\u000eJ#";
      e[24] = "R.Pg.NN4R;4Z^7\u0019*0RX2Cgл";
      e[25] = "Z`";
      e[26] = "^ \n&\u0011\u0005^ \u001dz\u001d\nDk\u001dd\u001d\u001fC\u001aK9OX";
      e[27] = "_dn{x%_dy't*E/y9t?B^+c {";
      e[28] = "e\u001a\u001e#<ry\u0000\u001c\u007f&fi\u0003Wn\"no\u0006\r#ĸ";
      e[29] = "3\u0015w\u000e\u001bM/\u000fuR\u0001Y?\f>C\u0005Q9\td\u000eѿ";
      e[30] = "% ?N\u0007y% (\u0012\u000bv?k(\f\u000bc8\u001ayTY";
      e[31] = "\u001a|9r|r\u001a|..p}\u00007.0ph\u0007F|n(/";
      e[32] = "!&\u001eTs\t=<\u001c\bi\u001d-?W\u0019m\u0015+:\rT`\f'z>\u0016n\u001e/8\n";
      e[33] = "@gkw\u001bJ@g|+\u0017EZ,|5\u0017P]](k@\u0013";
      e[34] = " ->dR@ -)8^O:f)&^Z=\u0017{s\r\u001e";
      e[35] = "`5\u0016kl\u001ad(\u0016zq\u001a''Ymv\u0006}(T0n\u001cg&K0N\u001cg&\nQ`\u0019l\"LSc\u0003";
      e[36] = long.class;
      f[36] = "java/lang/Long";
      e[37] = "\u001c.=\u000evD\u001c.*RzK\u0006e*Lz^\u0001\u0014{\u0013(\u0015";
      e[38] = "|~\"?k2|~5cg=f55}g(aDd'>k";
      e[39] = "HP=s\u0004gHP*/\bhR\u001b*1\b}Ujzd_;";
      e[40] = "\u001cBkO\u0017o\u001cB|\u0013\u001b`\u0006\t|\r\u001bu\u0001x-RC\"\u0011K~\u0012\tY@\u0013/";
      e[41] = "\u00038;9\u0012g\u00038,e\u001eh\u0019s,{\u001e}\u001e\u0002}$L6I>#v\f}2o|$F";
      e[42] = "~A\u007f]|ZuNn\u0012\u0016YaBeY";
      e[43] = "WJmc7ZWJz?;UM\u0001z!;@Jp*zh\u0005";
      e[44] = "D^xz\npD^o&\u0006\u007f^\u0015o8\u0006jYd;`Q";
      e[45] = "HJ\u000bK%oCE\u001a\u0004_kPN\u001cNGlAJ\u0011";
      e[46] = ".\u001e\u0015\u0005k@0\u0016\u000fJ#@*\u001c\u0017\r*[j,\u0016\u00145Y-\u001a\u0011";
      e[47] = "wQRLi\fwQE\u0010e\u0003m\u001aE\u000ee\u0016jk\u001eS5T";
      e[48] = "U?W\u000fA\u001dU?@SM\u0012Ot@MM\u0007H\u0005\u0016\u0012\u001eE";
      e[49] = "\t\u001f3@\u00031\t\u001f$\u001c\u000f>\u0013T$\u0002\u000f+\u0014%\u007f_^a";
      e[50] = "\n\u0012VT;\u0005\u0016\bT\b!\u0011\u0006\u000b\u001f\u0019%\u0019\u0000\u000eET(\u0000\fNP\u0019*\u0015\u0016\u0013^\b:^\u0012\u000fC\u0016-^,-X\u0002 \u001e!\u0001\\\u001b.\u00156\u000fD\b*\u0015\u0016";
      e[51] = "Wd\u0018*\nbWd\u000fv\u0006mM/\u000fh\u0006xJ^]6^<";
      e[52] = "Cl1*3KCl&v?DY'&h?Q^Vw7f\u0010";
      e[53] = "\u0005\\p:2\u000b\u0005\\gf>\u0004\u001f\u0017gx>\u0011\u0018f6&kZ";
      e[54] = "/i\u0007Qc|/i\u0010\ros5\"\u0010\u0013of2SBF<'";
      e[55] = "\u0013#\u0010\u001a\u0006p\u0013#\u0007F\n\u007f\th\u0007X\nj\u000e\u0019V\u0002^";
      e[56] = "@\"\u001es\u0004\u0018\\8\u001c/\u001e\fL;W>\u001a\u0004J>\rs¯";
      e[57] = "\u001bs\n#\u0011Z\u001bs\u001d\u007f\u001dU\u00018\u001da\u001d@\u0006IO4O\u0004";
      e[58] = "LSV\u0013}+LSAOq$V\u0018AQq1Qi\u0010\n)s";
      e[59] = "L\u0011g/\u001a\u007fL\u0011ps\u0016pVZpm\u0016eQ+!9E ";
      e[60] = ";Z&-]a;Z1qQn!\u00111oQ{&``1\u0004>";
      e[61] = "o\u000b\u0011h&}o\u000b\u00064*ru@\u0006**gr1W~{\"";
      e[62] = "l\b{gCRZ-{gT\u000eV\"a,T\u0010V7f]\u0005D\u0005r.";
      e[63] = "\u0014}";
      e[64] = "\u0019j\u0018?\u0005b\u0005p\u001ac\u001fv\u0015sQr\u001b~\u0013v\u000b?\u0016g\u001f6\u001er\u0014r\u0005k\u0010c\u00049\u0013v\u000bx\u0003nXQ2x\u000f~\u0018]\u0011e\u001ec\u000f";
      e[65] = "Px\\^W\u000bPxK\u0002[\u0004J3K\u001c[\u0011MB\u001c@\u000eZ";
      e[66] = "_Tx:yzCNzfcnSM1wd}U\blq\u007f{YHx:XjDRvzl";
      e[67] = "M%44R\u0000M%#h^\u000fWn#v^\u001aP\u001fr)\nY";
      e[68] = void.class;
      f[68] = "java/lang/Void";
      e[69] = "AT\u00142N/AT\u0003nB [\u001f\u0003pB5\\nQ)\u0012w";
      e[70] = "l\u0012R\u007f\u001a\"\"U\u0017x&$0S\t$J\u0016a\u0012Ry\u001bA4\u001e\u000fy^=d\u0014P~&}f^\u00039K9,\u0016\nC";
      e[71] = "\u0018\u0002\u0000 4x\t\u001d\n%Mo\u000f\u0010\u0007&!][SXqv\n\u0018\u0013\b8<j\u0004R[+M";
      e[72] = "c!(\u0010\u0006\u0001//6{ոp144GOLju/J=\u001a/rr\u0019P\u000e3s({R\u0010;qpBW\u001e63OJ\u0000Knt,\u0004G\u000eiHs\u001eA\u000e0s#\u0005FKRu=\u0019_\u0002/!+BDp85uF_\u001d,)t\u001c=";
      e[73] = "$z\nNJMq'\u0006BuR5v\nX\u001cQO'\u0019\\\u0017G2s\u000f\u0007\f5";
      e[74] = "lj\f4\"^.+Vf\u001dW},\u000e>qe)hWa&2-\"\f;oOy4W \u001d\u000fb2\f+`[ti\u0017Y @r2\u001c$tV))n%'P}o\u0002gf\n/P";
      e[75] = "l\u0006\u0011'+BlP\u00106A\u001c6[L'\u0016Kl\f\u0014K}I&\\R&9\u0003nU";
      e[76] = ".\u0011#@'\u0014b\u001f=+Ŵe#C5Af\bg\t}H\u001cY$\t.Qq\u001dnA'+ ^n\u0012>Fd\u0014&\u001bDH`\u001e#\nx\u0013!\u0005.x9\u0014{\u001dx\u0006y@w\u0014\u001fD!Wb\u0007$\u0014:P'e#\u001d8U~^s\u0006?\u0010\u001c";
      e[77] = "\u0002\u001dC\u0014\f3N\u0013]\u007f^B\u0003JI\u0014P>L\tEB7r\r\u0019O\u0018K=N\u0015\u0019\u007f";
      e[78] = "s\u0005\u0017\"yv|S\u0017\"\u0001xsA\u000e mJ.\u0001V}\u0001 l_\f5|tz\u0004\u0017G<o|_\u001c:hy'Dn~?c{T^ydvr]n{da`_U+\u007ff%=W{1ao\f\u0012xd-u=";
      e[79] = "H\u000b\u0000{_|\u0013J\u001bv-.J\u001a\u001f+zy\u0010JBG\u0011{Z\u001d\u0001*U1\u0012\u0014";
      e[80] = ">,{<|!p'r`\u00042-9\u0015:a3$:%ytlqE";
      e[81] = "\u001bUCi\u000e+U\u0012\u0006n2-G\u0014\u00182^\u001f\u0014PEd2!\u001b\u000eB-Nq\u0011QEU\u000e-V\u0016\u001an^6QSx";
      e[82] = "w\u0012YgUT/\u001e\u001dk\u0016,+B\u001fkO@\u0019\u0014S1\u0019\u0016N\u0013\u0006wVNuC\u001dp\u0013,";
      e[83] = "%M\u0014yL\u0000gK\u0016|*\u001f1\bJwF-eL\u0010.\u0011za\u0006HrX\u00075\u0010\u0013i*";
      e[84] = "\u001dB\u0010v\u0017U\u0018L\u001d4(\t\u001f^\u0019(D;O\u001f@s(P\u0017^\u0007-\u0013\u0000\fYBO";
      e[85] = "0\b_2|t?^_2\u0004z0LF0hHf\t\u0018o=\u001f`BD5vb4T\u001f.\u0004#8LX5?s#K\u001dW";
      e[86] = "+\u0015\\\tPq/\u0015\u0010\u0014\u0004\u0010wB\u001d\u000bY|E\u0016XR\u0006\u0010.J\u001d\u0015\\+~Q\u001aP>";
      e[87] = "N_$wB~\u001b\t`w\u0004C\u0019W3z\u0012\u0014N\u000ff%CCN_$wB~\u001b\t`w\u0004";
      e[88] = "`\u0006\u0002>Z/,\b\u001cUǤ^/\u0006\u000bm\u0019\"a\r\u00021";
      e[89] = "-\u0002H252-TI#_lw_\u00152\b;-\bJ^c9gX\u000b3's/Q";
      e[90] = "Cs+\u001fi!\u0001wi\\\u0002Ű~qa\u0003`8\u0003%wX{J";
      e[91] = "\u0010\u0018QrK=\u0012\u0005O7.#N+K7D;D.V0G.)^\u001cv\u0013=I\u001c\u001c1\u0011g)";
      e[92] = ",+\u00128\u001bLv;\u00158kO\u007f%\ra\u0007}+dV;T*.b\u001cl\u0011Gj(Tek\u0017`;\u000ft\u0016Cv`\u0014\u0006";
      e[93] = "TFW3e\u0017\\\u0016\fq\u0001\u0012@QR.m \u0017\u0013\bq=w\u0014\u0014\b.j\u001cR_K,lw";
      e[94] = "\u0018:e\fjN\u0004|zHPZ\u00029\u001e\r4F\u0011tb\noD\u001fE \u0010>F\u0000uc\u0005a\u0013\u007f{{\u001b4]O8nDa\"";
      e[95] = ",|(3]\u0005.\"#?%\f7}a'_\nP$\"?O\u001d=`hwFgl#h$_\n(i -%Z\"z{<X\u000e4!`N";
      e[96] = "Ul~\nL\u0004\u000f|y\n<\u0007\u0006baSP5R =\u000f\u0002bW%p^F\u000f\u0013o8W<^PokNQ\u001a\u001a'b4\u0000Y\u001at{YD\u0013R}\u0001\b\u0007\u0013\u0001dlLM[\b\u001e";
      e[97] = "n|\u0005\u0015\u0018tcy]\t{{?\u007f`\u0013\u0006$c{\r\u0007\u001a%9\u0019\n\u0004A#<t\u001e\u0018@y^s\u001dCF|3g\u0001B\u001c\u001e";
      e[98] = "_&>\u0018\u0002D\u0011a{\u001f>B\u0003geCRpP#4\u001a>\u001a\u001cygVCN\n\"|$";
      e[99] = "\"vH=,C7)O=N\u0014.\u007fFk\u0019Fu(\u001e<N\u00146pLw>\u0011>mO";
      e[100] = "\u000b$\u001cP6~I\"\u001eUPa\u001faB^<SK%\u001a\tl\u0004\u000b$\u001cP6~I\"\u001eUP";
      e[101] = "e\tW~\u000bG#B\u0014|\r,9]\u0011y\u0007@\u000b\u0001P'\\,%[\bc\u0004L-\u000bS!`";
      e[102] = "H<\bUn0\u0001wSY,[\u0014`\u0017Is7&6S\u0016)dqn\u0017R()M5VI%[J=RE~kJkST\u0014";
      e[103] = "m\u0017Z}>\u001e8A\u001e}x#:\u001fMpntmG\u0018/3#m\u0017Z}>\u001e8A\u001e}x";
      e[104] = "OSKY\u0006mD\u0018V\u000egdO\u0004S\u000f00\u0015V\r^gc\u001f\u000f\r\u001b\u001b3\u0015P\n";
      e[105] = "\u0003j{3xhOdeXȜ\u0019\u000e8m29tJr%;C%\trv\".aC:\u007fX\u007f\"Cif5;h\u000b`\u001c;?b\u000eq `~y\u0003\u0003ea}pTy'g\u007fu2~#?;~L>w32\u0019\u000ef`&!\"^}gcCc\\d}!1rCnxX";
      e[106] = ";\u001b^m5n`ZE`G<9\nA=\u0010kcZ\u001dQ{i)\r_<?#a\u0004";
      e[107] = "S;\f;\u001ak\u001f5\u0012PÉ\u001a\r2\u0002i\u001e#\b<\u000f+";
      e[108] = "y;(Q@mld/Q\":u2&\u0007uh.e~W\":m=,\u001bR?e /";
      e[109] = "\rk\fs+:\u0002=\fsS4\r/\u0015q?\u0006PhO.S(Ym\u001cp)j_o\u0019\u0016*:\u0005)\u0011v\"j^ku";
      e[110] = "JAX\u0016_\u0000H\\FS:\u000b\u001fR%\u0012\u0001\u0013\u0019DHVK[\u0010>\u0019KF\u001c\u0011\u0005IPAYs";
      e[111] = "]o\u0006/\u0011U\u001fkDlzո`mL3\u0018L\u001d9Zh\u0003>";
      e[112] = "B|::,V^:%~\u0016UH\u007fA;r^K2=<)\\E\u0003\u007f&x^Z3<3'\u000b%";
      e[113] = "\u0010_g\u0017\u001b9RYe\u0012}&\u0004\u001a9\u0019\u0011\u0014P^aNDCP^!\u0004\u001d=\u0017\u001e%\u0003\u001aC\u0010_g\u0017\u001b9RYe\u0012}";
      e[114] = "#hZBR\u0005e#\u0019@Tn\u007f<\u001cE^\u0002M`]\u001f\u0001np,Z\u0018[\u0003d0[B9";
      e[115] = "PwJn\r?_!Jnu1P3Sl\u0019\u0003\u0006v\r3OT\u0000=Qi\u0007)T+\nruiO-Qy\b=YvJ\u000b";
      e[116] = "\u001c$]B\u0000i\u001cr\\Sj7Fy\u0000B=`\u001c.].VbV~\u001eC\u0012(\u001ew";
      e[117] = ",}E}[o./O#jwh8$y\u0018mw6Y-\u000e6lD\u001a!\u0004kjtY4[>\u0015zA*\u000ep%9Tu[\u000f";
      e[118] = "\u0010p257\u001e\u0018 iwS\u001b\u0004g7(?)S%mvn~U~+11E\u0005e,tS";
      e[119] = "\f^&\rv[\u0001[~\u0011\u0015TUKC\u000bh\u000b\u0001Y.\u001ft\n[;)\u001c/\f^V=\u0000.V<Q>[(SQE\"Zr1";
      e[120] = "x1wt&$oxgmE9\u007fues)\u000b/4:$Ea`kgf85v0|\u0014";
      e[121] = "&T`\r|Z)\u0002`\r\u0004T&\u0010y\u000fhfw\\(V?1:Qb\u0016<\buRk\b\u0004";
      e[122] = "0\u0003]\u0003\u0014\u0002eU\u0019\u0003R?g\u000bJ\u000eDh0S\u001fV\u0013?0\u0003]\u0003\u0014\u0002eU\u0019\u0003R";
      e[123] = "B@%\u0012~VM\u0016%\u0012\u0006XB\u0004<\u0010jj\u001fDdH\u0006VO\u0019,H~\u0003\u0012\u0015 w";
      e[124] = "#\\\u0011/\u0011{#\u0005\u0001`C\u0019дgE\"\u0011{h\u001a\u00114J`";
      e[125] = "sd\u0011.\u007f\u0012e{Qj\u0013\u0007vrM9DT&'\u0016UzXq%Q)*R.\"";
      e[126] = "V#%tY^\u001a-;\u001fǺ/\u001es|v\u0004U\\u~sbV\f/8{\u0002^\\tz\u001f";
      e[127] = "\u0010.\u0007\u0018\bzExC\u0018NGG&\u0010\u0015X\u0010\u0010~EJ\bG\u0010.\u0007\u0018\bzExC\u0018N";
      e[128] = "z6\u0015\u000fu?80\u0017\n\u0013 nsK\u0001\u007f\u0012:7\u0011X/E>}I\u0004a8jk\u0012\u001f\u0013";
      e[129] = "\nQ?\u001b_5D\u0016z\u001cc3V\u0010d@\u000f\u0001\u0005U=\u001dc?\n\n>_\u001fo\u0000U9'\tnI\fg_\u001e'Y\u0015\u0004";
      e[130] = "$0\u0001vQP61X4l\u000f#6\u0002+\u0000=svSsl\u00003p_.\u0001\u0014/q\u0005L\u0006\u0017tw\u0000!\u0012\u000bu-b&\u0011Ps(\u000f2\rQ)J";
      e[131] = "#u\u0004\u0003f4##\u0005\u0012\fdq>]$khuE\u0000\u001dnfj8T\u000b5}\u0018";
      e[132] = "4I@\\%so\b[QW*:I[\u0007;\u0018m\u000b\u0007YoOn\rC\u001a71)MG\u001d0Ok\u000eJ\n-\"/D\u0002\u0003W,+N\u0007\u0012kwjU\n`";
      e[133] = "c\u001dNY }!\u001bL\\FbwX\u0010W*P#\u001cH\u000e}\u0007b@\u0014^w{e\u001b\u0016PF";
      e[134] = "p\bxV\\R'Pr\u0015&\u0005}\u0000|\u0006qR\"]'jKSe\b`\u0001D\u0005e\b";
      e[135] = "\u0017\tA|0\f\u0002VF|R[\u001b\u0000O*\u0005\t@W\u0017{R[\u0003\u000fE6\"^\u000b\u0012F";
      e[136] = "J/m\u001e30\u0016*i\u001a-\u000b\u0016)q\u0004(g${6]\u007f:s'q\u001fsyO|0\u0004~\u000b";
      e[137] = "\u001a%w\u001eO\u001f\u001a|gQ\u001d}Ϛ\u001e'\\\u0017\u0011^f\u007fPS\u001d\u001d";
      e[138] = "y$\f*O\u000b!(H&\fs%tJ&U\u001f\u0017 \f|\u000fO@$D$P\u0001=pR\u007fKs}kT$@\u000e)}\u000f?2N2{T4O\u001a$ OFK\u0018%cR&CH~!6";
      e[139] = "U\u0015b\u001e%fQ\u0015.\u0003q\u0007\tB#\u001c,k;\u0016gMq\u0007\u000fS$@9;T\u0012?MKd\u0010Tc\u000ew?QOn|2>RF9\u0006p8PC_\u0006%`\rV-\u0017:j\b/";
      e[140] = "\u000f=\"trk\n3/6M7\r!+*!\u0005\\mt}|R\u000e$)#=\"\u000b,4 Mn\u0005!5/v>\u001e&pM";
      e[141] = "=^\u0007l~\u00152\u001c\u0010mB\u000f2\u001b\u001f4.=aWOlrjc\u0002\u0003- Q3\u0019\u0004hB";
      e[142] = "V\u00067@7t\u000e@\"\u0007c\u0015\u0001Z\"\u001e?BV\u0003uFh\u0015V\u0002u\u001d8~\u0010I6\u001f>";
      e[143] = "\\d[~3FNe\u0002<\u000e\u0019[bX#b+\u000b\"\tz\u000eM\u000b%\u0004xm\u0003L`\u0003Dd\u0001\f#Z)p\u001d\ry8+n\u0015\u000f!\u0001.`\u0018M\u001eR94ATsF%5\u001b6tE~3\u001e[`Y\u007fi|\\c\u0002yl\u0011H\u007f\u0003#\u000e";
      e[144] = "'p\\2Y**u\u0004.:.sr^$:|,dS$W8f,Z^\u0006{f\u007fC3B1.v9";
      e[145] = "(q_BVn((O\r\u0004\fҋJ\u000bOVnc7_Y\ru";
      e[146] = "ATkn^\u007fT\u000bln<(M]e8kz\u0016\n=m<(URo$L-]Ol";
      e[147] = "t_m)<\u001bt\u0006}fnyȥd=jdD)\n56b\u0004 ";
      e[148] = "SSx\u0012/\u007fS\u0005y\u0003E*\u0005\u001f!\u0019)\u0018YSp~yt\u0019\t;\u0013=>Q\u0000AB~>\u0002\u0019,\u00064v\u000bc}E4%\u0012\u000e9\u000f|,hXqG)%XX'F8O";
      e[149] = "_<|l\u0014\u0011_j}}~O\u0005a!l)\u0018_6x\u0000B\u001a\u0015f?m\u0006P]o";
      e[150] = "-%\u007fdyja+a\u000fϜ\u001b!>zm0fu(!vB&n.z}?rxua\u000f\u007fi~.jr+\u007f%5\u0018v)~f(x~y%$L";
      e[151] = "v#\u001b(\u0004\".e\u000eoPC!\u007f\u000ev\f\u0014v&Z(\\Cv'Yu\u000b(0l\u001aw\r";
      e[152] = "\u0003/2x\u0005bXn)uw0\u0001>-( g[nsDKe\u001193)\u000f/Y0";
      e[153] = "v`\u0011_Vvt.\u0000GQ\u0006ΔQVXQx-j\u0006CV=O";
      e[154] = "\u000eG8BXEBI&)˓4\u0004\u001efE\t\u0004\u0004HgTc\r\u000f\u0012bK\u0003O\u000fU`\u0011c";
      e[155] = "As\u000b-\u001f+\u0001'\u0007$x0Q0\f2\u0014\u0002\u0005rUdEUN,\u001d2\u0014j[>\u0013lx(\u0003+\u00142\u0006hW'\u001dU";
      e[156] = "cd\u0015\u000e}\u000ec2\u0014\u001f\u0017P99H\u000e@\u0007cn\u0014b+\u0005)>V\u000foOa7";
      e[157] = " M\u0010$0*x\u0011\u0001:qHv\u0010\u0010\u0012m-t\u001b\u0017?k.b}Uoo4c\u0016\u001c$48!}";
      e[158] = "n(\u00174Cpis\u0002=J@9w\u00045F\u0017n,Yi\u0011@n(\u00174Cpis\u0002=J";
      e[159] = "<_S\u0013\u000b^1Z\u000b\u000fhOu@J\u007fT\u000f}PL\u0012\u0010E5Y6CSEf@[\u0007\u0019\ro:";
      e[160] = "QfR\u00125\u0019\u001f!\u0017\u0015\t\u001f\r'\tIe-_`P\u001e8z\u0003'\u0012\u0012{FXf\t\u001f\t";
      e[161] = "pNA%CZl\b^ayLzT]\"\u00146oU^2HJh\u000e\\<y\br_^#IKg\u0000\u000b\\";
      e[162] = "Lu\u001a\u00146j\u0016e\u001d\u0014Fi\u001f{\u0005M*[K:^\u001a{\fN<\u0014@<a\nv\\IF0Iv\u000fP+t\u0003>\u0006*";
      e[163] = "*E0<\u0005hq\u0004+1w1$E+g\u001b\u0003p\u0001q=w75BwrKltYz\u0000Ko8S1m\u000f%pZK";
      e[164] = ")eKQv\u0004);Y\u001dK\u001c\" YF'.rb\u0004\u0010K\u001epeEJq\u000b(bF!w\u001c3\"[\u001a'\u00074g9";
      e[165] = "W\u0002p9D)W[`v\u0016KЈ9$4D)\u001cDp\"\u001f2";
      e[166] = "\u0000\"wdDv\u0000{g+\u0016\u0014ǩ\u0019''\u0016hH(b$C$R";
      e[167] = "p=H\u0017b\u0000*-O\u0017\u0012\u0003#3WN~1wp\u0007\u0013(frtFCh\u000b6>\u000eJ\u0012[<-U[o\u000f*vN)";
      e[168] = "\nr\f{g\u0017Ht\u000e~\u0001\b\u001e7Rum:Js\b,9mN9Pps\u0010\u001a/\u000bk\u0001";
      e[169] = "\u0017`F&[#@8Le!t\u001ahBvv#D?\u001a\u001a\\g\u001a\u007f@ \u0019v\u0006d";
      e[170] = "a/2(3\u0018/!f3PO\u007f'<:\u0007\u001d$qclPQ};*n!\u0011q.c";
      e[171] = "6\u0003$6N@>S\u007ft*E\"\u0014!+FwuVx}\u0016 vQ<w\u0016F0U1}S 6Q\u007f%LZtW} *]p\u000f9+T\u001d$\u00030L\u0013\u001ar\n/-\u0017\u001a>\u0017{L";
      e[172] = "\u0006>s\"|_\u001a\u007f 1\rQ\u001d,x7Z\u0006Gz'[w@\u00138m;k\u0001@+";
      e[173] = "vo\u0004+F\u0012d!\u0014:$˧\u0019\u007f\u0001|\u0018\u001e&c\u0005x\u001c";
      e[174] = "+u%c\t()'/=8'\u007f0DgJ*p>93\\qkLz?V,m|9*\ty\u0012";
      e[175] = "He\\#Ve\u00168Dg6O+n\u0006a\n=H A$\r\u0001D?Rc\t8A1_!6kVe\u00068[\u007fJd\\Z";
      e[176] = "]D?.*z\u0011J!EĪ\u000bU\u00149| kWF3\"";
      e[177] = " ?#'[C i\"61\u001dzb~'fJ 5 K\rHje`&I\u0002\"l";
      e[178] = "|Z=~isoS%`\u0017ɰ\u001f\u0002{'+,|L<b,\u0010\"A$~emvW\u007fe\u0017scHzn+(\"Sw\u001c";
      e[179] = "\u001b{\f0\u000f(Wu\u0012[ǁYIn\u0010gFe\u0012/\u000bj4h\u0017)WgW&PlP[\b<Vl\t`X'Q)kfF;H`\u00162P`S\u0012\u0001&\u000edH\u007f\u0015:\u000f>*";
      e[180] = "\u00159BK\u001ee[2K\u0017ff\n,L2\u0000x\u00171E\u0017ffT+F\u001d\u0005t\bi\u0011s\u0018p\u0005hT\u000fV{\f4,";
      e[181] = "zcAF9G?`\u0014\n#v&2\rZ/\u001a\u0014fK\u0002pHCfOH1\u0018%$\u001cSpGC";
      e[182] = "rIQi,0p\u0014\u001daQhf\nJa<Rg\tWi<\tp\u0017\\pix0\u001bI9Q{`\u0005Jnnnr\u000b\u0014\u0002#iq\u0013A=6{\u007fM-m1`9K\u0014h?m{t";
      e[183] = "}tXi\"M?p\u001a*Iћ@v\u0012u+T=\"\u0004.0&y!\n*-H|*](2&";
      e[184] = ".%=dZJs?d|b\u0015 Dj{\u0002L1}=#\b\u000f";
      e[185] = "%j\" '\u001c~+9-UE+j9{9w\u007f.c,U\u001c}g3f8X7/:\u001ci\u001b7|#q-Q\u007fuY nQ,l4d$\u0019%\u0016e'$J<{!mlCF";
      e[186] = "FNS;\u001d\u0014\n@MPɕe\u0010XO)\u001c\t\f\u001ePm";
      e[187] = "Ys`O|8\f%$O:\u0005\u0005wfF'i7$ \u0018\u007f8`#\"^:e\u001edbZ=b`";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = f(672647282662365L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(672647282662365L, 0L);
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
                     e[var4] = var19;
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
               var23 = f(672647282662365L, 0L);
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
         if (var8 != 164 && var8 != 226 && var8 != 238 && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_38E9C6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
