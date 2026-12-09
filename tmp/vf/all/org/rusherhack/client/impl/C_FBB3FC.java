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
import net.minecraft.class_243;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_FBB3FC extends Command {
   private class_243 Қ;
   private class_243 Ā;
   private class_243 l;
   private class_243 ɼ;
   private static final long b = C_D10D50.a(-6011713075394271507L, 6785396579162532326L, MethodHandles.lookup().lookupClass()).a(17291362330157L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[58];
   private static final String[] i = new String[58];

   @Subscribe
   private void Έ(EventEntity$Remove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FBB3FC.b J
      // 003: ldc2_w 8974861706062
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1066230570386622144
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 1063297199596364710
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/world/EventEntity.getEntity ()Lnet/minecraft/class_1297;
      // 021: dup
      // 022: astore 5
      // 024: aload 4
      // 026: ifnull 051
      // 029: instanceof net/minecraft/class_1672
      // 02c: ifeq 12a
      // 02f: goto 03f
      // 032: ldc2_w 1067137544128868043
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w 1067137544128868043
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_1672
      // 054: astore 0
      // 055: aload 1
      // 056: ldc2_w 1066517298515547263
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // 05f: aload 4
      // 061: ifnull 0e5
      // 064: ifnonnull 0db
      // 067: goto 077
      // 06a: ldc2_w 1067137544128868043
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: sipush 10314
      // 07a: ldc2_w 8097145754430533791
      // 07d: lload 2
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc "First eye of ender set, please go further away and throw another one."
      // 083: new net/minecraft/class_243
      // 086: aload 1
      // 087: dup_x1
      // 088: dup
      // 089: pop2
      // 08a: dup
      // 08b: aload 0
      // 08c: ldc2_w 1065919555678173996
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 095: aload 0
      // 096: ldc2_w 1065152648203751522
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 09f: aload 0
      // 0a0: ldc2_w 1065849013413033010
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 0a9: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0ac: ldc2_w 1066517298515547263
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: putfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // 0b5: ldc2_w 1065682752387552303
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/String
      // 0be: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0c1: ldc2_w 1066183342866579927
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast java/lang/String
      // 0ca: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 0cd: return
      // 0ce: ldc2_w 1067137544128868043
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 1
      // 0dc: ldc2_w 1066031084840092016
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // 0e5: ifnonnull 12a
      // 0e8: new net/minecraft/class_243
      // 0eb: aload 1
      // 0ec: dup_x1
      // 0ed: dup
      // 0ee: pop2
      // 0ef: dup
      // 0f0: aload 0
      // 0f1: ldc2_w 1065919555678173996
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 0fa: aload 0
      // 0fb: ldc2_w 1065152648203751522
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 104: aload 0
      // 105: ldc2_w 1065849013413033010
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 10e: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 111: ldc2_w 1066031084840092016
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: putfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // 11a: goto 12a
      // 11d: ldc2_w 1067137544128868043
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: return
   }

   @Subscribe
   private void Ò(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FBB3FC.b J
      // 003: ldc2_w 75897705364284
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2972852791045038414
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -2972418777630169229
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 021: aload 4
      // 023: ifnull 053
      // 026: ifnull 35b
      // 029: goto 039
      // 02c: ldc2_w -2973089476345235783
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w -2972574783849247731
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // 043: goto 053
      // 046: ldc2_w -2973089476345235783
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast net/minecraft/class_151
      // 04f: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 052: athrow
      // 053: aload 4
      // 055: ifnull 085
      // 058: ifnull 35b
      // 05b: goto 06b
      // 05e: ldc2_w -2973089476345235783
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 1
      // 06c: ldc2_w -2974217983398647043
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: getfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // 075: goto 085
      // 078: ldc2_w -2973089476345235783
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: aload 4
      // 087: ifnull 0b7
      // 08a: ifnull 35b
      // 08d: goto 09d
      // 090: ldc2_w -2973089476345235783
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: aload 1
      // 09e: ldc2_w -2974345316748306174
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // 0a7: goto 0b7
      // 0aa: ldc2_w -2973089476345235783
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: ifnull 35b
      // 0ba: bipush 4
      // 0bb: bipush 1
      // 0bc: dup
      // 0bd: pop2
      // 0be: newarray 7
      // 0c0: bipush 1
      // 0c1: dup
      // 0c2: pop2
      // 0c3: dup
      // 0c4: bipush 3
      // 0c5: bipush 3
      // 0c6: ixor
      // 0c7: bipush 1
      // 0c8: dup
      // 0c9: pop2
      // 0ca: aload 1
      // 0cb: ldc2_w -2974217983398647043
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // 0d4: ldc2_w -2972466057487777296
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getfield net/minecraft/class_243.field_1352 D
      // 0dd: dastore
      // 0de: dup
      // 0df: bipush 2
      // 0e0: bipush 3
      // 0e1: ixor
      // 0e2: dup
      // 0e3: dup
      // 0e4: pop2
      // 0e5: aload 1
      // 0e6: ldc2_w -2974217983398647043
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // 0ef: ldc2_w -2972756419492499933
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield net/minecraft/class_243.field_1350 D
      // 0f8: dastore
      // 0f9: dup
      // 0fa: bipush 2
      // 0fb: bipush 1
      // 0fc: dup
      // 0fd: pop2
      // 0fe: aload 1
      // 0ff: ldc2_w -2974345316748306174
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // 108: ldc2_w -2972466057487777296
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield net/minecraft/class_243.field_1352 D
      // 111: dastore
      // 112: dup
      // 113: bipush 3
      // 114: bipush 1
      // 115: dup
      // 116: pop2
      // 117: aload 1
      // 118: ldc2_w -2974345316748306174
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: getfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // 121: ldc2_w -2972756419492499933
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: getfield net/minecraft/class_243.field_1350 D
      // 12a: dastore
      // 12b: astore 0
      // 12c: bipush 4
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: newarray 7
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: dup
      // 136: bipush 3
      // 137: bipush 3
      // 138: ixor
      // 139: bipush 1
      // 13a: dup
      // 13b: pop2
      // 13c: aload 1
      // 13d: ldc2_w -2972418777630169229
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: getfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 146: ldc2_w -2972466057487777296
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield net/minecraft/class_243.field_1352 D
      // 14f: dastore
      // 150: dup
      // 151: bipush 3
      // 152: bipush 5
      // 153: iand
      // 154: dup
      // 155: dup
      // 156: pop2
      // 157: aload 1
      // 158: ldc2_w -2972418777630169229
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: getfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 161: ldc2_w -2972756419492499933
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: getfield net/minecraft/class_243.field_1350 D
      // 16a: dastore
      // 16b: dup
      // 16c: bipush 2
      // 16d: bipush 1
      // 16e: dup
      // 16f: pop2
      // 170: aload 1
      // 171: ldc2_w -2972574783849247731
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // 17a: ldc2_w -2972466057487777296
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield net/minecraft/class_243.field_1352 D
      // 183: dastore
      // 184: dup
      // 185: bipush 3
      // 186: bipush 1
      // 187: dup
      // 188: pop2
      // 189: aload 1
      // 18a: ldc2_w -2972574783849247731
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: getfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // 193: ldc2_w -2972756419492499933
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: getfield net/minecraft/class_243.field_1350 D
      // 19c: dastore
      // 19d: astore 5
      // 19f: aload 4
      // 1a1: ifnull 2a2
      // 1a4: aload 0
      // 1a5: aload 5
      // 1a7: ldc2_w -2972601297348345676
      // 1aa: lload 2
      // 1ab: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)[D bsm=org/rusherhack/client/impl/C_FBB3FC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: dup
      // 1b1: astore 0
      // 1b2: bipush 3
      // 1b3: bipush 4
      // 1b4: iand
      // 1b5: bipush 1
      // 1b6: dup
      // 1b7: pop2
      // 1b8: daload
      // 1b9: ldc2_w -2973228449391387044
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokestatic java/lang/Double.isNaN (D)Z
      // 1c2: ifne 25b
      // 1c5: aload 0
      // 1c6: bipush 3
      // 1c7: bipush 5
      // 1c8: iand
      // 1c9: dup
      // 1ca: dup
      // 1cb: pop2
      // 1cc: daload
      // 1cd: ldc2_w -2973228449391387044
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: invokestatic java/lang/Double.isNaN (D)Z
      // 1d6: aload 4
      // 1d8: ifnull 21f
      // 1db: goto 1eb
      // 1de: ldc2_w -2973089476345235783
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: ifne 25b
      // 1ee: goto 1fe
      // 1f1: ldc2_w -2973089476345235783
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_151
      // 1fa: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fd: athrow
      // 1fe: aload 0
      // 1ff: bipush 5
      // 200: bipush 3
      // 201: ishr
      // 202: bipush 1
      // 203: dup
      // 204: pop2
      // 205: daload
      // 206: ldc2_w -2972952270543908249
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokestatic java/lang/Double.isInfinite (D)Z
      // 20f: goto 21f
      // 212: ldc2_w -2973089476345235783
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: aload 4
      // 221: ifnull 258
      // 224: ifne 25b
      // 227: goto 237
      // 22a: ldc2_w -2973089476345235783
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast net/minecraft/class_151
      // 233: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 236: athrow
      // 237: aload 0
      // 238: bipush 5
      // 239: bipush 2
      // 23a: ishr
      // 23b: dup
      // 23c: dup
      // 23d: pop2
      // 23e: daload
      // 23f: ldc2_w -2972952270543908249
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: invokestatic java/lang/Double.isInfinite (D)Z
      // 248: goto 258
      // 24b: ldc2_w -2973089476345235783
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: checkcast net/minecraft/class_151
      // 254: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 257: athrow
      // 258: ifeq 2a3
      // 25b: ldc2_w -2972700248037876650
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 264: aload 1
      // 265: ldc2_w -2972912779609139819
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: invokevirtual org/rusherhack/core/event/EventBus.unsubscribe (Ljava/lang/Object;)V
      // 26e: sipush 23785
      // 271: ldc2_w 7456333213637205059
      // 274: lload 2
      // 275: lxor
      // 276: pop2
      // 277: pop
      // 278: ldc "<enc:68f2ccb2>"
      // 27a: ldc2_w -2973151900443043000
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: checkcast java/lang/String
      // 283: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 286: ldc2_w -2974182014745994843
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: checkcast java/lang/String
      // 28f: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 292: goto 2a2
      // 295: ldc2_w -2973089476345235783
      // 298: lload 2
      // 299: pop2
      // 29a: pop2
      // 29b: checkcast net/minecraft/class_151
      // 29e: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a1: athrow
      // 2a2: return
      // 2a3: aload 1
      // 2a4: aconst_null
      // 2a5: dup
      // 2a6: aload 1
      // 2a7: dup_x1
      // 2a8: aload 1
      // 2a9: aconst_null
      // 2aa: dup_x1
      // 2ab: ldc2_w -2972418777630169229
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: putfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 2b4: ldc2_w -2972574783849247731
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: putfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // 2bd: ldc2_w -2974217983398647043
      // 2c0: lload 2
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: putfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // 2c6: ldc2_w -2974345316748306174
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: putfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // 2cf: sipush 7438
      // 2d2: ldc2_w -2972700248037876650
      // 2d5: lload 2
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 2db: aload 1
      // 2dc: ldc2_w -2972912779609139819
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: invokevirtual org/rusherhack/core/event/EventBus.unsubscribe (Ljava/lang/Object;)V
      // 2e5: ldc2_w 1552598340183432616
      // 2e8: lload 2
      // 2e9: lxor
      // 2ea: pop2
      // 2eb: pop
      // 2ec: ldc "<enc:37a907cb>"
      // 2ee: ldc2_w -2974524199853896611
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: checkcast java/lang/String
      // 2f7: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2fa: bipush 2
      // 2fb: bipush 1
      // 2fc: dup
      // 2fd: pop2
      // 2fe: anewarray 111
      // 301: bipush 1
      // 302: dup
      // 303: pop2
      // 304: dup
      // 305: bipush 1
      // 306: dup
      // 307: pop2
      // 308: aload 0
      // 309: bipush 3
      // 30a: bipush 4
      // 30b: iand
      // 30c: dup_x1
      // 30d: bipush 1
      // 30e: dup
      // 30f: pop2
      // 310: daload
      // 311: d2i
      // 312: ldc2_w -2973491734637904977
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 31b: aastore
      // 31c: dup
      // 31d: bipush 1
      // 31e: dup
      // 31f: pop2
      // 320: aload 0
      // 321: bipush 5
      // 322: bipush 2
      // 323: ishr
      // 324: dup
      // 325: dup_x2
      // 326: dup
      // 327: pop2
      // 328: daload
      // 329: d2i
      // 32a: ldc2_w -2973491734637904977
      // 32d: lload 2
      // 32e: pop2
      // 32f: pop2
      // 330: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 333: aastore
      // 334: ldc2_w -2974130261775536539
      // 337: lload 2
      // 338: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_FBB3FC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: sipush 1625
      // 340: ldc2_w 2146841044505429745
      // 343: lload 2
      // 344: lxor
      // 345: pop2
      // 346: pop
      // 347: ldc "Stronghold located at "
      // 349: swap
      // 34a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 34f: ldc2_w -2974182014745994843
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: checkcast java/lang/String
      // 358: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 35b: return
   }

   public C_FBB3FC() {
      long var1 = b ^ 57417928117556L;
      short var10003 = 16004;
      long var10004 = 4452379397875025953L ^ var1;
      short var7 = 13160;
      long var10005 = 8297954371202598341L ^ var1;
      super("findstronghold", "Triangulate where the coords to a stronghold can be");
      int var3 = 1;
      String[] var10001 = new String[3];
      var3 = (boolean)1;
      var3 = 5 >> 3;
      boolean var11 = true;
      short var8 = 1392;
      var10005 = 2917454171325199324L ^ var1;
      var10005 = 2355431808580336213L;
      var10001[var3] = "triangulate";
      var3 = 3 >> 1;
      int var14 = 3 >> 1;
      short var9 = 5914;
      var10005 = 2989527881626804668L ^ var1;
      var10005 = 2356877007815535936L;
      var10001[var3] = "stronghold";
      boolean var17 = true;
      short var10 = 30701;
      var10005 = 2004843897393611084L ^ var1;
      var10005 = 2355431808580336213L;
      var10001[2] = "endportal";
      b<"ç">(this, var10001, 2355476447962793743L, var1);
   }

   @CommandExecutor
   private String ȳ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_FBB3FC.b J
      // 03: ldc2_w 35231147322790
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4601505440415987672
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -4602562589398041171
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnull 54
      // 1f: ldc2_w -4600454398609529070
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull 60
      // 2b: goto 3b
      // 2e: ldc2_w -4600686700610691037
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w -4602562589398041171
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: goto 54
      // 47: ldc2_w -4600686700610691037
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: ldc2_w -4600717661619806288
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5d: ifnonnull 8b
      // 60: new org/rusherhack/core/command/exceptions/ValidationException
      // 63: dup
      // 64: sipush 31668
      // 67: ldc2_w 7718387966723026305
      // 6a: lload 1
      // 6b: lxor
      // 6c: pop2
      // 6d: pop
      // 6e: ldc_w "You must be in-game to use this command."
      // 71: ldc2_w -4600608348632412718
      // 74: lload 1
      // 75: pop2
      // 76: pop2
      // 77: checkcast java/lang/String
      // 7a: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 7d: athrow
      // 7e: ldc2_w -4600686700610691037
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: aload 0
      // 8c: aconst_null
      // 8d: dup
      // 8e: aload 0
      // 8f: dup_x1
      // 90: aload 0
      // 91: aconst_null
      // 92: dup_x1
      // 93: ldc2_w -4601062728736034327
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: putfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 9c: ldc2_w -4601218708807820649
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: putfield org/rusherhack/client/impl/C_FBB3FC.l Lnet/minecraft/class_243;
      // a5: ldc2_w -4601815096330486681
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: putfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // ae: ldc2_w -4601722532488294504
      // b1: lload 1
      // b2: pop2
      // b3: pop2
      // b4: putfield org/rusherhack/client/impl/C_FBB3FC.ɼ Lnet/minecraft/class_243;
      // b7: sipush 2942
      // ba: ldc2_w -4601344207741941044
      // bd: lload 1
      // be: pop2
      // bf: pop2
      // c0: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // c3: aload 0
      // c4: ldc2_w -4600921255529671368
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // cd: ldc2_w 3092824312536210767
      // d0: lload 1
      // d1: lxor
      // d2: pop2
      // d3: pop
      // d4: ldc_w "<enc:f80a0ad>"
      // d7: ldc2_w -4602053255841260857
      // da: lload 1
      // db: pop2
      // dc: pop2
      // dd: checkcast java/lang/String
      // e0: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // e3: areturn
   }

   @Subscribe
   private void Ȓ(EventEntity$Add param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FBB3FC.b J
      // 003: ldc2_w 116278767795110
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7627863132612256216
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -7626293173420262578
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/world/EventEntity.getEntity ()Lnet/minecraft/class_1297;
      // 021: dup
      // 022: astore 5
      // 024: aload 4
      // 026: ifnull 051
      // 029: instanceof net/minecraft/class_1672
      // 02c: ifeq 12b
      // 02f: goto 03f
      // 032: ldc2_w -7627028377930615261
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w -7627028377930615261
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_1672
      // 054: astore 0
      // 055: aload 1
      // 056: ldc2_w -7627422006630848535
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 05f: aload 4
      // 061: ifnull 0c1
      // 064: ifnonnull 0b7
      // 067: goto 077
      // 06a: ldc2_w -7627028377930615261
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: new net/minecraft/class_243
      // 07a: aload 1
      // 07b: dup_x1
      // 07c: dup
      // 07d: pop2
      // 07e: dup
      // 07f: aload 0
      // 080: ldc2_w -7628383254139018300
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 089: aload 0
      // 08a: ldc2_w -7629010527408633718
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 093: aload 0
      // 094: ldc2_w -7628312790318928678
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 09d: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0a0: ldc2_w -7627422006630848535
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: putfield org/rusherhack/client/impl/C_FBB3FC.Қ Lnet/minecraft/class_243;
      // 0a9: return
      // 0aa: ldc2_w -7627028377930615261
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: aload 1
      // 0b8: ldc2_w -7628156283957040537
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // 0c1: ifnonnull 12b
      // 0c4: sipush 16504
      // 0c7: ldc2_w 6124101396219789390
      // 0ca: lload 2
      // 0cb: lxor
      // 0cc: pop2
      // 0cd: pop
      // 0ce: ldc_w "8-\\r \\u001B$H6\\t(\\u001CoFo"
      // 0d1: new net/minecraft/class_243
      // 0d4: aload 1
      // 0d5: dup_x1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: dup
      // 0d9: aload 0
      // 0da: ldc2_w -7628383254139018300
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 0e3: aload 0
      // 0e4: ldc2_w -7629010527408633718
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 0ed: aload 0
      // 0ee: ldc2_w -7628312790318928678
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 0f7: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0fa: ldc2_w -7628156283957040537
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: putfield org/rusherhack/client/impl/C_FBB3FC.Ā Lnet/minecraft/class_243;
      // 103: ldc2_w -7627106693403190318
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: checkcast java/lang/String
      // 10c: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 10f: ldc2_w -7628048898479105729
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/String
      // 118: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 11b: goto 12b
      // 11e: ldc2_w -7627028377930615261
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/C_FBB3FC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: return
   }

   static {
      d();
      long var0 = b ^ 14550612763062L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[12];
      int var7 = 0;
      String var6 = "O©ù\u009e7²k\u0097l\u0087Ý9.~ÜäÊoÄ)eruLH¿u\u009d\u0001D0ó±2va°\u0097E:\u0006xø\f¬\u0006Ø\u000bíÐ¤ºì÷b9Ë<¼½\u0087ô\u0001ù¬åZ\u0005ÿl¾\u008c\tª\u0082\u0093ínÎÀ\u001eNTb\u00929ë\u008c'=ûl\u001eÝ\u000bÙÍ ¥ppùï©\u0094=XºOu,(\u0016ÓMÙ\u0082Îv~\u001d\u0094ð\u0012Ùþ¤ØcE \u0016)í±Ú\u008a9\rdm\b\u008a^µ\u0093úL\u009c[\u000b¸Y¥¨Oé`6ðÅ®M(\u0001gGYß%\u00129\r\u001e±gM\u001a\"[þ½¯\u000b6c\u008cp\u008f\u0088µÖ\u0097\u001ewq\u00844\u0015À¦Ñ`Mhe\u000b2ëÊl¦\te;\u001dÑ[X#Iá+âEm\u0084pûG^\u0098\u0010\u0088\u001d',ÌrI,ÖÑxët`En\u0084\u001e\u008e\u000f \u0004!y\u000eûu-¤é[a/ÄÃ~Å\u0094Ü{³tÎ½*¥ÃÄ\u009c\u0099´\u0081ø\u0088\u0095}tJýÉdS½h6Z\u009bÜ\t)\u0001ª©\u001cW'(§jÍ9Aig\u009b\u001aØ£ñ%A\u009c\u0018[t\u00106½$\nÇZô\u0015ºÝ?¶v³\u001d\u008dq³Â\u001ef\u0018Çó\u0087â\u00198 ²f;\u0013Éû\u0080xôÍ2\u0091j\u0094Æ\u0002¥\u0018ò?ìÓ\u0003ê\u0011¸\u0096åè nÏ\u009d¼¡\u0012\u0006õQ\u0003ý9p\u000f\u000b¤7\u0098:köB.,J\u001b\u0005\u0090hõ\u009e\"âõû\u0088Þ!Õ³\u001cg¹\u0017úÐv\u0083ÚÐÎj\u001d´\",¾o\u0092%+\u0085#E&²\u0099\u0082D\u000eo\u008aPWsq¸Ã\u009cb\nßöô\u0000\u008e\t\"\u0005E\u0080¿øp(W÷\\\fqß\u0014 Õn\u000e\u0095Ã\u0085ãohÀf©ï>£XÞZÂr!\u0099";
      int var8 = "O©ù\u009e7²k\u0097l\u0087Ý9.~ÜäÊoÄ)eruLH¿u\u009d\u0001D0ó±2va°\u0097E:\u0006xø\f¬\u0006Ø\u000bíÐ¤ºì÷b9Ë<¼½\u0087ô\u0001ù¬åZ\u0005ÿl¾\u008c\tª\u0082\u0093ínÎÀ\u001eNTb\u00929ë\u008c'=ûl\u001eÝ\u000bÙÍ ¥ppùï©\u0094=XºOu,(\u0016ÓMÙ\u0082Îv~\u001d\u0094ð\u0012Ùþ¤ØcE \u0016)í±Ú\u008a9\rdm\b\u008a^µ\u0093úL\u009c[\u000b¸Y¥¨Oé`6ðÅ®M(\u0001gGYß%\u00129\r\u001e±gM\u001a\"[þ½¯\u000b6c\u008cp\u008f\u0088µÖ\u0097\u001ewq\u00844\u0015À¦Ñ`Mhe\u000b2ëÊl¦\te;\u001dÑ[X#Iá+âEm\u0084pûG^\u0098\u0010\u0088\u001d',ÌrI,ÖÑxët`En\u0084\u001e\u008e\u000f \u0004!y\u000eûu-¤é[a/ÄÃ~Å\u0094Ü{³tÎ½*¥ÃÄ\u009c\u0099´\u0081ø\u0088\u0095}tJýÉdS½h6Z\u009bÜ\t)\u0001ª©\u001cW'(§jÍ9Aig\u009b\u001aØ£ñ%A\u009c\u0018[t\u00106½$\nÇZô\u0015ºÝ?¶v³\u001d\u008dq³Â\u001ef\u0018Çó\u0087â\u00198 ²f;\u0013Éû\u0080xôÍ2\u0091j\u0094Æ\u0002¥\u0018ò?ìÓ\u0003ê\u0011¸\u0096åè nÏ\u009d¼¡\u0012\u0006õQ\u0003ý9p\u000f\u000b¤7\u0098:köB.,J\u001b\u0005\u0090hõ\u009e\"âõû\u0088Þ!Õ³\u001cg¹\u0017úÐv\u0083ÚÐÎj\u001d´\",¾o\u0092%+\u0085#E&²\u0099\u0082D\u000eo\u008aPWsq¸Ã\u009cb\nßöô\u0000\u008e\t\"\u0005E\u0080¿øp(W÷\\\fqß\u0014 Õn\u000e\u0095Ã\u0085ãohÀf©ï>£XÞZÂr!\u0099"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[12];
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

                  var6 = "Ø\u0016I£½ìQt\u001f'\u009b\u009a¥°_YËêÁ\u0086\u0011x\u0002\u007f=\f\u0085'¿¨Ç@X2\u0012*\u0005ü2\rsZbî\u0095»\u0002\u0013\u0016ÖöKª\u0000=\\\u0089\b\u000fê¥g\u0014öPý\u0096\u001as\u0088\r\u001eö±AùãMýÉ\u008erðc\u0086\u0095\u001b.ý¡ù\u0095¨\t\u001c\u0010,\u0001\u0014Ì<°yïó|#[qÂ\u0016>é\u0093xoj\u000f \u000e\u0014";
                  var8 = "Ø\u0016I£½ìQt\u001f'\u009b\u009a¥°_YËêÁ\u0086\u0011x\u0002\u007f=\f\u0085'¿¨Ç@X2\u0012*\u0005ü2\rsZbî\u0095»\u0002\u0013\u0016ÖöKª\u0000=\\\u0089\b\u000fê¥g\u0014öPý\u0096\u001as\u0088\r\u001eö±AùãMýÉ\u008erðc\u0086\u0095\u001b.ý¡ù\u0095¨\t\u001c\u0010,\u0001\u0014Ì<°yïó|#[qÂ\u0016>é\u0093xoj\u000f \u000e\u0014"
                     .length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22042;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_FBB3FC", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_FBB3FC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 12;
               case 1 -> 43;
               case 2 -> 1;
               case 3 -> 41;
               case 4 -> 53;
               case 5 -> 34;
               case 6 -> 36;
               case 7 -> 2;
               case 8 -> 59;
               case 9 -> 6;
               case 10 -> 5;
               case 11 -> 31;
               case 12 -> 47;
               case 13 -> 49;
               case 14 -> 11;
               case 15 -> 63;
               case 16 -> 44;
               case 17 -> 18;
               case 18 -> 17;
               case 19 -> 8;
               case 20 -> 38;
               case 21 -> 27;
               case 22 -> 7;
               case 23 -> 30;
               case 24 -> 15;
               case 25 -> 16;
               case 26 -> 61;
               case 27 -> 54;
               case 28 -> 29;
               case 29 -> 23;
               case 30 -> 33;
               case 31 -> 40;
               case 32 -> 45;
               case 33 -> 57;
               case 34 -> 3;
               case 35 -> 24;
               case 36 -> 10;
               case 37 -> 50;
               case 38 -> 35;
               case 39 -> 55;
               case 40 -> 26;
               case 41 -> 0;
               case 42 -> 28;
               case 43 -> 9;
               case 44 -> 46;
               case 45 -> 37;
               case 46 -> 19;
               case 47 -> 56;
               case 48 -> 42;
               case 49 -> 4;
               case 50 -> 13;
               case 51 -> 62;
               case 52 -> 60;
               case 53 -> 58;
               case 54 -> 21;
               case 55 -> 22;
               case 56 -> 14;
               case 57 -> 48;
               case 58 -> 39;
               case 59 -> 25;
               case 60 -> 51;
               case 61 -> 20;
               case 62 -> 52;
               default -> 32;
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

   private static void d() {
      h[0] = "7u>RN\u0001+o<\u000eT\u0015;lw\u001fP\u001d=i-R]\u00041)<\nY\u001a,tw\u000bS\u00064cw9J\u00116s\u001c\u0012H\u001d,~";
      h[1] = "&%2\u0011\u0014U&%%M\u0018Z<n%S\u0018O;\u001fw\r@\u000b";
      h[2] = "\u001e\u001f\u007f\u0011n=\u0002\u0005}Mt)\u0012\u00066\\p!\u0014\u0003l\u0011u%\u0001\u00016ɭ";
      h[3] = "i!s+j~i!dwfqsjdifdt\u001b514";
      h[4] = "WZCiNrK@A5Tf[C\n$Pn]FPi]wQ\u0006Q3UkK\u0006K%Vb[\\WilkYQA5qbK[E Y";
      h[5] = "@,\fb,+K#\u001d-Q3X$\u0014d";
      h[6] = "N\u0012\u00146\u000f[N\u0012\u0003j\u0003TTY\u0003t\u0003AS(Q.U\u0000";
      h[7] = double.class;
      i[7] = "java/lang/Double";
      h[8] = "k6%-Ehk62qIgq}2oIrv\f`6\u0019";
      h[9] = "\u001bw\u0015b\u0000\u001e\u0007m\u0017>\u001a\n\u0017n\\/\u001e\u0002\u0011k\u0006b\u0013\u001b\u001d+\u00078\u001b\u0007\u0007+1$\u0013\u001f!q\u001b \u0001";
      h[10] = void.class;
      i[10] = "java/lang/Void";
      h[11] = "3O\u001ekmU/U\u001c7wA?VW&sI9S\rkvM,QWŽ";
      h[12] = "A\u001e \u000b\u0012\u0016]\u0004\"W\b\u0002M\u0007iF\u000f\u0011KB$J\r\u000eO\u0002#\u000b!\u0001]\u00185D\u0003\u0017m\u0003*H\u0001\rJ";
      h[13] = "\u0015V)dT\u0001`v\"kEN\u001dn1lL\u0007u";
      h[14] = "\u0019N3\\T\"\u0005T1\u0000N6\u0015Wz\u0011J>\u0013R \\G'\u001f\u0012!\u001b\b \u001fR0\u001dQy\u0015S:\u0006C/\u0002\u0012\u0017\u001dH#\u0013D 3E#\u001fS:";
      h[15] = "(\n\u0004\u00057\u0006#\u0005\u0015JP\u00046\u000e\u0015\u0001k";
      h[16] = int.class;
      i[16] = "java/lang/Integer";
      h[17] = "c4Uc<=h;D,V>|7Og";
      h[18] = boolean.class;
      i[18] = "java/lang/Boolean";
      h[19] = "$\u0007iT\u0011b8\u001dk\b\u000bv(\u001e \u0019\fe.[k\f\u0006y?[K\f\u0006y?7{\t";
      h[20] = "\\`I\"VkWoXm7e\\d\\7";
      h[21] = "p[\u001c\u0018\tS\u0005{\u0017\u0017\u0018\u001cdu\u001c\u001c\u001cF\u0010";
      h[22] = "\u0012\u001eE+\u0014p\u000e\u0004Gw\u000ed\u001e\u0007\ff\nl\u0018\u0002V+й";
      h[23] = "^<\u007f#h3B&}\u007fr'R%6nu4T`mys*B`Uln.d:qai";
      h[24] = "j&";
      h[25] = "d\"";
      h[26] = "}\u0012";
      h[27] = "\u0019XaqO>\u0019Xv-C1\u0003\u0013v3C$\u0004b&n\u0012";
      h[28] = "|Lj>\u0005A|L}b\tNf\u0007}|\t[av)$^";
      h[29] = "Mvw\r\u001dqMv`Q\u0011~W=`O\u0011kPL5\u0010H";
      h[30] = "-'\bD')1=\n\u0018==!>A\t95';\u001bD4,+{(\u0006:>#9\u001c";
      h[31] = "]\rX\n~bQHMf*6O~R\u001a$'B3K\u0004|<IYZ\u001a8[";
      h[32] = "e^7\u001b\u0004\u0005uQ'I>\u0001eK#\u0019y\u0011\fE>\u000eDC7Q<\u0018D\u007fe^7\u001b\u0004\u0005uQ'I>";
      h[33] = "1`\u0002Wq1#d\u001b@\u0011v p\u0012Ekl7wiC h#\"\f\u0017ip`\u001aV@q|lw\u0012\u0014wf]";
      h[34] = "E\u001a)N!H\u0016\u0011,D\u001a\u0017FF3RM@\u0018\u0011k>x\u000bFKkGu\u001dX\u001a";
      h[35] = "\u0003:4:\u0012u\u0019c:2b(\u0013@!\u0017bt\u0003t9oR)\u000fi+Q\t)\n=/=\u0013xRkH";
      h[36] = "\u001e\u00125\u0012D(V\b>\u0003ty$T%S\u001e<]^;QMU\u001f\u001dn\u0000\u001d,\u0015\u0003lSt";
      h[37] = "r-%\u0015E\u0014%9iS8\u001cKo%\u001f_\u000f/8o\u0013Yuv fIB\u0011!jjO8";
      h[38] = "*jEJw\u000bya@@LT)6_V\u001b\u0003vk\u0004:/\u0005t1GZ(\u00064?";
      h[39] = "\fMn>\u0003q\u0016\u0014`6s,\u001c0t;\u0012+\u0006\r\u007fUN&\u0015\u0000,e\u0013*\b\u0012\u0012>\u0013/\\\u0016~$Bw\nq";
      h[40] = "+se;3B9w|,S\u0003!rs((\u0015=hd/S\u0013vlpz6G?t3Bl\u0010'x?/(D!b\u000e";
      h[41] = "\u00167r}\u0002\u0004Bpmdz˯&0q!\u0010\t_:o#C`";
      h[42] = ">YpYt\u001f5\u0010|DD\u0014e\u0005jN\u0013C?U6\"y\u0011v\u00190\u0012$\u001dk\u000b";
      h[43] = "`\u000edH8?e\u001bnP\u0000ԛ\u000e\u0005xGy=2\u0017|^n";
      h[44] = "\u007fW\u001f/\u0004qm\tE5y&yS\u00114\u001d$lZ;/\u0005 jL\u0017\"\u0005,wQz(F!,\tK$\u0018s(7\u001bv\u0015q.\u0006\u0017(Gu\u0010VE%Es!Z\u001bwAM";
      h[45] = "a_\u001e\u000e[[6KRH&^X\u001a]K]\n=\u0011\u0014G@";
      h[46] = "I{\"\\NaB2.A~j\u0012'8K)=Hwf'Co\u0001;b\u0017\u001ec\u001c)";
      h[47] = "7\u0005ra#S`\u0011>'^Ҡ\u000e@1$%\u0002kKx(8";
      h[48] = "k=W3*3fpQu\u0016c7-s+wc ,AO';0.^+k7k+:pxj*pW4,l0A";
      h[49] = "N\u00009dL\u0011[\u000f\u007f6%E'WueO\u0000^]kg\u001ci\u001c\u001e>6L\u0010\u0016\u0000<e%";
      h[50] = "2(\u0010G7wd \u001b\u0012N(c,\u001aE\"\u001a4kA\u001bqM3;\bSp}n7\u0015AN";
      h[51] = "-\u001f6y\u0010R{\u0017=,i\r|\u001b<{\u0005?+\\g&Ph,\f.mWXq\u00003\u007fi";
      h[52] = "X8[0\u001fh\u000f,\u0017vbɽa}\u0018u\u00199\u0004vQy\u0004";
      h[53] = "9|UG\u001dPnh\u0019\u0001`Ĺ\u00009\u0016\u0002\u001b\u0001e2_\u000e\u0006";
      h[54] = "CYy,\u000bn\u0018]y8m(\u0007A\"(mk\u000f\u0019.=\u0014a\u0011\u001b}TR>\u001dQu9\u0016j\u001bKD";
      h[55] = "t\u001e\u0006oVf~\u0000\u0004<?q(\u0016ZlC\u001ft\u001e\u0006oVf~\u0000\u0004<?r0\u001eO|\u000f!$\u001e[\u0005\u0004mv\u0006V|\u000estU?";
      h[56] = "vd'H\u001ar{ .\u0004ql~\u001a)I\u000fy.+zB\ns";
      h[57] = "j'\u0014\u0015Q5</\u001f@(j;#\u001e\u0017DXldEI\u0018\u000fk4\f\u0001\u0016?68\u0011\u0013(";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(1449020911419149L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1449020911419149L, 0L);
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
               var23 = n(1449020911419149L, 0L);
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
         if (var8 != 227 && var8 != 254 && var8 != 229 && var8 != 218) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 252) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FBB3FC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
