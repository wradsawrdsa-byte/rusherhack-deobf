package org.rusherhack.client.api.utils;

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
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerUtils implements Globals {
   private static float ҧ;
   private static Setting[] ǆ;
   private static final long a = C_D10D50.a(1540597273866410200L, 6629559907451942211L, MethodHandles.lookup().lookupClass()).a(49356613709829L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[74];
   private static final String[] f = new String[74];

   public static PlayerInput getInput(class_746 var0) {
      long var1 = a ^ 96042717035322L;

      try {
         if (var0 == null) {
            return null;
         }
      } catch (class_151 var3) {
         long var10001 = -6352458448388436713L;
         throw a(var3);
      }

      return new PlayerInput(var0);
   }

   public static double getEntityReach() {
      long var0 = a ^ 88105107536309L;
      long var10000 = -6532103427412142092L;
      long var10001 = -6538773464856913256L;
      var10001 = -6537944398172950471L;
      return Globals.mc.field_1724.method_55755();
   }

   public static double getCurrentSpeed() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/PlayerUtils.a J
      // 03: ldc2_w 85913428414781
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 5606560857240807136
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w 5607351557210128252
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 5605154352545591824
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: aload 2
      // 25: ifnonnull 79
      // 28: ifnonnull 4a
      // 2b: goto 3b
      // 2e: ldc2_w 5607141825766303504
      // 31: lload 0
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: dconst_0
      // 3c: dreturn
      // 3d: ldc2_w 5607141825766303504
      // 40: lload 0
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: ldc2_w 5607351557210128252
      // 4d: lload 0
      // 4e: pop2
      // 4f: pop2
      // 50: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 53: aload 2
      // 54: ifnonnull b0
      // 57: ldc2_w 5605154352545591824
      // 5a: lload 0
      // 5b: pop2
      // 5c: pop2
      // 5d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60: ldc2_w 5604742773214332338
      // 63: lload 0
      // 64: pop2
      // 65: pop2
      // 66: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 69: goto 79
      // 6c: ldc2_w 5607141825766303504
      // 6f: lload 0
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: ifnull a7
      // 7c: ldc2_w 5607351557210128252
      // 7f: lload 0
      // 80: pop2
      // 81: pop2
      // 82: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 85: ldc2_w 5605154352545591824
      // 88: lload 0
      // 89: pop2
      // 8a: pop2
      // 8b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8e: ldc2_w 5604742773214332338
      // 91: lload 0
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 97: goto b9
      // 9a: ldc2_w 5607141825766303504
      // 9d: lload 0
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: ldc2_w 5607351557210128252
      // aa: lload 0
      // ab: pop2
      // ac: pop2
      // ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b0: ldc2_w 5605154352545591824
      // b3: lload 0
      // b4: pop2
      // b5: pop2
      // b6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b9: astore 3
      // ba: aload 3
      // bb: ldc2_w 5606149108749165833
      // be: lload 0
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // c4: aload 3
      // c5: dup_x2
      // c6: ldc2_w 5606207874245137724
      // c9: lload 0
      // ca: pop2
      // cb: pop2
      // cc: getfield net/minecraft/class_1297.field_6038 D
      // cf: dsub
      // d0: dstore 4
      // d2: ldc2_w 5607283938366205337
      // d5: lload 0
      // d6: pop2
      // d7: pop2
      // d8: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // db: aload 3
      // dc: ldc2_w 5604650170458344765
      // df: lload 0
      // e0: pop2
      // e1: pop2
      // e2: getfield net/minecraft/class_1297.field_5989 D
      // e5: dsub
      // e6: dstore 6
      // e8: dload 4
      // ea: dup2
      // eb: dmul
      // ec: dload 6
      // ee: dup2
      // ef: dmul
      // f0: dadd
      // f1: ldc2_w 5606995048460743697
      // f4: lload 0
      // f5: pop2
      // f6: pop2
      // f7: invokestatic java/lang/Math.sqrt (D)D
      // fa: dreturn
   }

   public static List<class_1799> getArmorStacks() {
      long var0 = a ^ 31109117025027L;
      long var10000 = 571678839374181698L;
      long var10001 = 574156484331026478L;
      var10001 = 571995784995089364L;
      return getArmorStacks((class_1309)Globals.mc.field_1724);
   }

   public static double getBlockReach() {
      long var0 = a ^ 64517805738171L;
      long var10000 = 1465679815103964922L;
      long var10001 = 1463659576631208854L;
      var10001 = 1464816900111863459L;
      return Globals.mc.field_1724.method_55754();
   }

   public static double[] getDirectionalSpeed(class_746 param0, float param1, double param2, float param4, float param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/PlayerUtils.a J
      // 003: ldc2_w 30733666861185
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 6661620676603459420
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 013: astore 8
      // 015: aload 0
      // 016: fload 4
      // 018: fstore 0
      // 019: astore 4
      // 01b: aload 4
      // 01d: ifnonnull 04a
      // 020: bipush 2
      // 021: bipush 1
      // 022: dup
      // 023: pop2
      // 024: newarray 7
      // 026: bipush 1
      // 027: dup
      // 028: pop2
      // 029: dup
      // 02a: bipush 3
      // 02b: bipush 2
      // 02c: ishr
      // 02d: bipush 1
      // 02e: dup
      // 02f: pop2
      // 030: dconst_0
      // 031: dastore
      // 032: dup
      // 033: bipush 3
      // 034: bipush 1
      // 035: ishr
      // 036: dup
      // 037: dup
      // 038: pop2
      // 039: dconst_0
      // 03a: dastore
      // 03b: areturn
      // 03c: ldc2_w 6659913559019042476
      // 03f: lload 6
      // 041: pop2
      // 042: pop2
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: fload 0
      // 04b: fconst_0
      // 04c: aload 8
      // 04e: ifnonnull 1b8
      // 051: fcmpl
      // 052: ifeq 1b5
      // 055: goto 066
      // 058: ldc2_w 6659913559019042476
      // 05b: lload 6
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: fload 5
      // 068: fconst_0
      // 069: fcmpl
      // 06a: aload 8
      // 06c: ifnonnull 112
      // 06f: goto 080
      // 072: ldc2_w 6659913559019042476
      // 075: lload 6
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: ifle 0fd
      // 083: goto 094
      // 086: ldc2_w 6659913559019042476
      // 089: lload 6
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: fload 1
      // 095: fload 0
      // 096: fconst_0
      // 097: fcmpl
      // 098: aload 8
      // 09a: ifnonnull 0f2
      // 09d: goto 0ae
      // 0a0: ldc2_w 6659913559019042476
      // 0a3: lload 6
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: ifle 0e4
      // 0b1: goto 0c2
      // 0b4: ldc2_w 6659913559019042476
      // 0b7: lload 6
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: sipush 17051
      // 0c5: ldc2_w 4549252671299831498
      // 0c8: lload 6
      // 0ca: lxor
      // 0cb: invokedynamic c (IJ)I bsm=org/rusherhack/client/api/utils/PlayerUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: bipush 1
      // 0d1: dup
      // 0d2: pop2
      // 0d3: goto 0f5
      // 0d6: ldc2_w 6659913559019042476
      // 0d9: lload 6
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: sipush 21071
      // 0e7: ldc2_w 7534831485471053341
      // 0ea: lload 6
      // 0ec: lxor
      // 0ed: invokedynamic c (IJ)I bsm=org/rusherhack/client/api/utils/PlayerUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: bipush 1
      // 0f3: dup
      // 0f4: pop2
      // 0f5: i2f
      // 0f6: fadd
      // 0f7: fstore 1
      // 0f8: aload 8
      // 0fa: ifnull 18f
      // 0fd: fload 5
      // 0ff: fconst_0
      // 100: fcmpg
      // 101: goto 112
      // 104: ldc2_w 6659913559019042476
      // 107: lload 6
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: aload 8
      // 114: ifnonnull 1ab
      // 117: ifge 18f
      // 11a: goto 12b
      // 11d: ldc2_w 6659913559019042476
      // 120: lload 6
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: fload 1
      // 12c: fload 0
      // 12d: fconst_0
      // 12e: fcmpl
      // 12f: aload 8
      // 131: ifnonnull 189
      // 134: goto 145
      // 137: ldc2_w 6659913559019042476
      // 13a: lload 6
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: ifle 17b
      // 148: goto 159
      // 14b: ldc2_w 6659913559019042476
      // 14e: lload 6
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: sipush 32420
      // 15c: ldc2_w 4792868762058521332
      // 15f: lload 6
      // 161: lxor
      // 162: invokedynamic c (IJ)I bsm=org/rusherhack/client/api/utils/PlayerUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: bipush 1
      // 168: dup
      // 169: pop2
      // 16a: goto 18c
      // 16d: ldc2_w 6659913559019042476
      // 170: lload 6
      // 172: pop2
      // 173: pop2
      // 174: checkcast net/minecraft/class_151
      // 177: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17a: athrow
      // 17b: sipush 22498
      // 17e: ldc2_w 7921152435669390257
      // 181: lload 6
      // 183: lxor
      // 184: invokedynamic c (IJ)I bsm=org/rusherhack/client/api/utils/PlayerUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: bipush 1
      // 18a: dup
      // 18b: pop2
      // 18c: i2f
      // 18d: fadd
      // 18e: fstore 1
      // 18f: fconst_0
      // 190: fstore 5
      // 192: fload 0
      // 193: aload 8
      // 195: ifnonnull 1af
      // 198: fconst_0
      // 199: fcmpl
      // 19a: goto 1ab
      // 19d: ldc2_w 6659913559019042476
      // 1a0: lload 6
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_151
      // 1a7: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1aa: athrow
      // 1ab: ifle 1b2
      // 1ae: fconst_1
      // 1af: goto 1b4
      // 1b2: ldc -1.0
      // 1b4: fstore 0
      // 1b5: fload 1
      // 1b6: ldc 90.0
      // 1b8: fadd
      // 1b9: f2d
      // 1ba: ldc2_w 6661545492504629995
      // 1bd: lload 6
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokestatic java/lang/Math.toRadians (D)D
      // 1c4: dup2
      // 1c5: dstore 9
      // 1c7: ldc2_w 6662681913037785258
      // 1ca: lload 6
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: invokestatic java/lang/Math.cos (D)D
      // 1d1: dstore 11
      // 1d3: dload 9
      // 1d5: ldc2_w 6661320711345126837
      // 1d8: lload 6
      // 1da: pop2
      // 1db: pop2
      // 1dc: invokestatic java/lang/Math.sin (D)D
      // 1df: dstore 9
      // 1e1: fload 0
      // 1e2: f2d
      // 1e3: dload 2
      // 1e4: dmul
      // 1e5: dload 11
      // 1e7: dmul
      // 1e8: fload 5
      // 1ea: f2d
      // 1eb: dload 2
      // 1ec: dmul
      // 1ed: dload 9
      // 1ef: dmul
      // 1f0: dadd
      // 1f1: dstore 13
      // 1f3: fload 0
      // 1f4: f2d
      // 1f5: dload 2
      // 1f6: dmul
      // 1f7: dload 9
      // 1f9: dmul
      // 1fa: fload 5
      // 1fc: f2d
      // 1fd: dload 2
      // 1fe: dmul
      // 1ff: dload 11
      // 201: dmul
      // 202: dsub
      // 203: dstore 2
      // 204: bipush 2
      // 205: bipush 1
      // 206: dup
      // 207: pop2
      // 208: newarray 7
      // 20a: bipush 1
      // 20b: dup
      // 20c: pop2
      // 20d: dup
      // 20e: bipush 3
      // 20f: bipush 2
      // 210: ishr
      // 211: bipush 1
      // 212: dup
      // 213: pop2
      // 214: dload 13
      // 216: dastore
      // 217: dup
      // 218: bipush 3
      // 219: bipush 1
      // 21a: ishr
      // 21b: dup
      // 21c: dup
      // 21d: pop2
      // 21e: dload 2
      // 21f: dastore
      // 220: areturn
   }

   public static void setFallDistance(float var0) {
      long var1 = a ^ 107409464506882L;
      long var10000 = -6418052664149027773L;
      long var10001 = -6415749592432961233L;
      double var3 = (double)var0;
      long var10002 = -6417392831506164382L;
      Globals.mc.field_1724.field_6017 = var3;
      var10001 = -6415409202927635106L;
      ҧ = var0;
   }

   public static PlayerInput getInput() {
      long var0 = a ^ 127989947306449L;
      long var10002 = -8269335912114552944L;
      long var10003 = -8276005970211032324L;
      return new PlayerInput(Globals.mc.field_1724);
   }

   @Subscribe(
      priority = -999
   )
   private static void Ñ(EventMove param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/PlayerUtils.a J
      // 03: ldc2_w 111412887283889
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8377445251174014828
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 3
      // 13: ifnonnull db
      // 16: aload 0
      // 17: ldc2_w 8385117480433587528
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 20: dconst_0
      // 21: dcmpg
      // 22: ifge d1
      // 25: goto 35
      // 28: ldc2_w 8384781936982826652
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: ldc2_w 8384994417736287984
      // 38: lload 1
      // 39: pop2
      // 3a: pop2
      // 3b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e: ldc2_w 8378288880373648284
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 47: ldc2_w 8378908660168015312
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 50: aload 3
      // 51: ifnonnull a2
      // 54: goto 64
      // 57: ldc2_w 8384781936982826652
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: ifne d1
      // 67: goto 77
      // 6a: ldc2_w 8384781936982826652
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: ldc2_w 8384994417736287984
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 80: ldc2_w 8378288880373648284
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 89: ldc2_w 8378324557886431321
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 92: goto a2
      // 95: ldc2_w 8384781936982826652
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: ifne d1
      // a5: ldc2_w 8378075973971748845
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: getstatic org/rusherhack/client/api/utils/PlayerUtils.ҧ F
      // ae: aload 0
      // af: ldc2_w 8385117480433587528
      // b2: lload 1
      // b3: pop2
      // b4: pop2
      // b5: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // b8: d2f
      // b9: fsub
      // ba: ldc2_w 8378075973971748845
      // bd: lload 1
      // be: pop2
      // bf: pop2
      // c0: putstatic org/rusherhack/client/api/utils/PlayerUtils.ҧ F
      // c3: return
      // c4: ldc2_w 8384781936982826652
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: checkcast net/minecraft/class_151
      // cd: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0: athrow
      // d1: fconst_0
      // d2: ldc2_w 8378075973971748845
      // d5: lload 1
      // d6: pop2
      // d7: pop2
      // d8: putstatic org/rusherhack/client/api/utils/PlayerUtils.ҧ F
      // db: return
   }

   public static float getFallDistance() {
      long var0 = a ^ 100144736747178L;
      long var10000 = 2476937966622503414L;
      return ҧ;
   }

   public static List<class_1799> getArmorStacks(class_1309 var0) {
      long var1 = a ^ 93702228482552L;

      try {
         if (var0 == null) {
            long var4 = -8860611453170540309L;
            return List.of();
         }
      } catch (class_151 var3) {
         long var10001 = -8857020449597165611L;
         throw a(var3);
      }

      int var10002 = 1;
      class_1799[] var10000 = new class_1799[4];
      var10002 = (boolean)1;
      var10002 = 2 & 5;
      int var10004 = 1;
      long var8 = -8858849937345824829L;
      long var10005 = -8859348728170889368L;
      var10000[var10002] = var0.method_6118(class_1304.field_6169);
      var10002 = 2 ^ 3;
      var10004 = 2 ^ 3;
      long var10 = -8859069854486039375L;
      var10005 = -8859348728170889368L;
      var10000[var10002] = var0.method_6118(class_1304.field_6174);
      boolean var11 = true;
      long var12 = -8858654919851844017L;
      var10005 = -8859348728170889368L;
      var10000[2] = var0.method_6118(class_1304.field_6172);
      var11 = true;
      long var14 = -8860468214744404490L;
      var10005 = -8859348728170889368L;
      var10000[3] = var0.method_6118(class_1304.field_6166);
      return b<"E">(var10000, -8859240815207229363L, var1);
   }

   public static double[] getDirectionalSpeed(float var0, double var1) {
      long var3 = a ^ 32726388257159L;
      long var10000 = -5950658734444191802L;
      return b<"E">(b<"U">(Globals.mc, -5948179994270756182L, var3), var0, var1, -5947454363797710508L, var3);
   }

   public static class_2338 getEyeBlockPos() {
      long var0 = a ^ 43087725315477L;
      long var10002 = 6447247680007580628L;
      long var10003 = 6440687588492240568L;
      var10003 = 6441468327000444087L;
      int var2 = Globals.mc.field_1724.method_31477();
      var10003 = 6447247680007580628L;
      long var10004 = 6440687588492240568L;
      var10004 = 6441095641804326705L;
      double var5 = Globals.mc.field_1724.method_23320();
      var10004 = 6444573680396576148L;
      int var6 = class_3532.method_15357(var5);
      var10004 = 6447247680007580628L;
      long var10005 = 6440687588492240568L;
      var10005 = 6441268016568066890L;
      return new class_2338(var2, var6, Globals.mc.field_1724.method_31479());
   }

   @Deprecated(
      forRemoval = true
   )
   public static boolean hasHorizontalInput() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/PlayerUtils.a J
      // 03: ldc2_w 44218492816953
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 1354149111562893796
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w 1356911545722599674
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 1b: dup
      // 1c: astore 3
      // 1d: aload 2
      // 1e: ifnonnull 49
      // 21: ifnonnull 48
      // 24: goto 34
      // 27: ldc2_w 1356981914005043220
      // 2a: lload 0
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast net/minecraft/class_151
      // 30: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33: athrow
      // 34: bipush 2
      // 35: bipush 5
      // 36: iand
      // 37: bipush 1
      // 38: dup
      // 39: pop2
      // 3a: ireturn
      // 3b: ldc2_w 1356981914005043220
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 3
      // 49: ldc2_w 1357342827122570437
      // 4c: lload 0
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 52: ireturn
   }

   public static boolean isStuck() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/PlayerUtils.a J
      // 03: ldc2_w 108427716499947
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 367234526270058038
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w 362394867719567274
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 369205634984426182
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 27: ldc2_w 367460585726225239
      // 2a: lload 0
      // 2b: pop2
      // 2c: pop2
      // 2d: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.getStuckSpeedMultiplier ()Lnet/minecraft/class_243; 1
      // 32: ldc2_w 362445092916665113
      // 35: lload 0
      // 36: pop2
      // 37: pop2
      // 38: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 3b: ldc2_w 369075302578946243
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 44: aload 2
      // 45: ifnonnull 73
      // 48: ifne 6f
      // 4b: goto 5b
      // 4e: ldc2_w 362185136012160966
      // 51: lload 0
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: bipush 3
      // 5c: bipush 5
      // 5d: iand
      // 5e: dup
      // 5f: dup
      // 60: pop2
      // 61: ireturn
      // 62: ldc2_w 362185136012160966
      // 65: lload 0
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: bipush 0
      // 70: bipush 1
      // 71: dup
      // 72: pop2
      // 73: ireturn
   }

   public static double[] getDirectionalSpeed(class_746 var0, float var1, double var2) {
      long var4 = a ^ 92436548755655L;
      PlayerInput var7 = b<"E">(var0, -4885428863266281247L, var4);
      long var10004 = -4885258078613262282L;
      float var10003 = var7.y();
      long var10005 = -4886288312051058994L;
      return b<"E">(var0, var1, var2, var10003, var7.x(), -4887960393801444921L, var4);
   }

   public static double[] getDirectionalSpeed(double var0) {
      long var2 = a ^ 60528599579016L;
      long var10000 = -6529047758568761399L;
      class_746 var4 = b<"U">(Globals.mc, -6522062182912746843L, var2);
      long var10001 = -6529047758568761399L;
      return b<"E">(var4, b<"ÿ">(b<"U">(Globals.mc, -6522062182912746843L, var2), -6522637150046595985L, var2), var0, -6523095676556963493L, var2);
   }

   static {
      long var11 = a ^ 37380522678869L;
      b();
      Setting[] var10000 = new Setting[5];
      b<"E">(var10000, 479436340509412509L, var11);
      Cipher var0;
      Cipher var14 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var14.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "5v´x\u00adD\u0080hôÏ\u0002U\u0089@§\u009a";
      int var5 = "5v´x\u00adD\u0080hôÏ\u0002U\u0089@§\u009a".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var15 = var6;
         var10001 = var3++;
         long var19 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var21 = -1;

         while (true) {
            long var8 = var19;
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
            long var23 = ((long)var10[0] & 255L) << 56
               | ((long)var10[1] & 255L) << 48
               | ((long)var10[2] & 255L) << 40
               | ((long)var10[3] & 255L) << 32
               | ((long)var10[4] & 255L) << 24
               | ((long)var10[5] & 255L) << 16
               | ((long)var10[6] & 255L) << 8
               | (long)var10[7] & 255L;
            switch (var21) {
               case 0:
                  var15[var10001] = var23;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[4];
                     long var18 = 477560912304493833L;
                     ҧ = 0.0F;
                     return;
                  }
                  break;
               default:
                  var15[var10001] = var23;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "Â÷[\\\u0005\u0096@\u0095zu\f]×\u0082ºØ";
                  var5 = "Â÷[\\\u0005\u0096@\u0095zu\f]×\u0082ºØ".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var15 = var6;
            var10001 = var3++;
            var19 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var21 = 0;
         }
      }
   }

   public static void Ϝ(Setting[] var0) {
      ǆ = var0;
   }

   public static Setting[] ƛ() {
      return ǆ;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22574;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/PlayerUtils", var14);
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
         throw new RuntimeException("org/rusherhack/client/api/utils/PlayerUtils" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 21;
               case 1 -> 47;
               case 2 -> 59;
               case 3 -> 14;
               case 4 -> 4;
               case 5 -> 35;
               case 6 -> 51;
               case 7 -> 62;
               case 8 -> 58;
               case 9 -> 30;
               case 10 -> 8;
               case 11 -> 10;
               case 12 -> 45;
               case 13 -> 46;
               case 14 -> 27;
               case 15 -> 37;
               case 16 -> 44;
               case 17 -> 18;
               case 18 -> 11;
               case 19 -> 49;
               case 20 -> 19;
               case 21 -> 3;
               case 22 -> 34;
               case 23 -> 23;
               case 24 -> 39;
               case 25 -> 29;
               case 26 -> 60;
               case 27 -> 61;
               case 28 -> 5;
               case 29 -> 7;
               case 30 -> 13;
               case 31 -> 9;
               case 32 -> 63;
               case 33 -> 50;
               case 34 -> 24;
               case 35 -> 0;
               case 36 -> 20;
               case 37 -> 40;
               case 38 -> 16;
               case 39 -> 31;
               case 40 -> 32;
               case 41 -> 36;
               case 42 -> 48;
               case 43 -> 1;
               case 44 -> 52;
               case 45 -> 2;
               case 46 -> 15;
               case 47 -> 57;
               case 48 -> 42;
               case 49 -> 56;
               case 50 -> 17;
               case 51 -> 22;
               case 52 -> 6;
               case 53 -> 53;
               case 54 -> 33;
               case 55 -> 12;
               case 56 -> 41;
               case 57 -> 38;
               case 58 -> 26;
               case 59 -> 55;
               case 60 -> 28;
               case 61 -> 43;
               case 62 -> 25;
               default -> 54;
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
      e[0] = "\u0001\u0000U<8[\u001f\bOsZG\u0018\u0015";
      e[1] = "T-\u001f\u001a\u007f\u0012T-\bFs\u001dNf\bXs\bI\u0017Z\u0007\"B";
      e[2] = "kc\bvV\u001akc\u001f*Z\u0015q(\u001f4Z\u0000vYMk\u000bG";
      e[3] = "m`N\u0017_cm`YKSlw+YUSypZ\u000b\u000e\u000b3";
      e[4] = "p\u0010Ok\fq|\u0018N E}|\u0012O*\u00050p\u0010N)\u000e}gQn,\u0018j`";
      e[5] = "$R@i%\u0004QrKf4K0|@m0\u0011D";
      e[6] = "N+P\u0003j*P#JL\u0005-V+_.-,P";
      e[7] = ":T|3CD&N~oYP6M5~]X0Ho3PA<\bniX]&\bKqPH0TNiX]&";
      e[8] = "G\u00171X\u0000yG\u0017&\u0004\fv]\\&\u001a\fcZ-tC\\";
      e[9] = "g\u000fX\tmG{\u0015ZUwSk\u0016\u0011Ds[m\u0013K\t~BaSJSv^{SvSz_]\tVKl";
      e[10] = "{8?'\n}p7.hwec0'!";
      e[11] = "PS\u00001U&LI\u0002mO2\\JI|K:ZO\u00131F#V\u000f\u0012kN?L\u000f\b}M6\\U\u00141w?^X\u0002mn=OT\u0013";
      e[12] = boolean.class;
      f[12] = "java/lang/Boolean";
      e[13] = float.class;
      f[13] = "java/lang/Float";
      e[14] = "Xr6X\u0003.Xr!\u0004\u000f!B9!\u001a\u000f4EHqC]u";
      e[15] = double.class;
      f[15] = "java/lang/Double";
      e[16] = int.class;
      f[16] = "java/lang/Integer";
      e[17] = "g\u001fi\u0012B&g\u001f~NN)}T~PN<z%.\r\u001f";
      e[18] = "`\u001fK!po`\u001f\\}|`zT\\c|u}%\b;+";
      e[19] = "&B4GkY:X6\u001bqM*[}\nuE,^'Gx\\ \u001e\u0014\u0005vN(\\ ";
      e[20] = "J3";
      e[21] = "\u001fl";
      e[22] = "177\u000f#K\u0018\u000e+\u0015!\u0017\u0002\u001a;\u0016j\u0006\u0005\t=S7\u0000\u001e\u000f1\u0013#K9\u001e,\t-\u000b\r@";
      e[23] = void.class;
      f[23] = "java/lang/Void";
      e[24] = "\u001d!^T\u000bV\u001d!I\b\u0007Y\u0007jI\u0016\u0007L\u0000\u001b\u0018NU";
      e[25] = "0Q\u001em!&;^\u000f\"@(0U\u000bx";
      e[26] = "cS\u0019y\u0017:\u007fI\u001b%\r.oJP4\t&iO\ny\u0004?e\u000f\u001f4\u0006*\u007fR\u0011%\u0016aiO\n>\u00116\"h3>\u001d&bd\u0010#\f;u";
      e[27] = "9#\u0000@%32,\u0011\u000fF>'*";
      e[28] = "(BbDz'(Bu\u0018v(2\tu\u0006v=5x'X.y";
      e[29] = "gs3h\u0005b{i14\u001fvkjz%\u001b~mo h\u0016ga/10\u0012y|rz6\u001bvqd&h2amo \u000b\u0018am";
      e[30] = "W'\u0016\u007f14\u0016b\u000faA!\u000b&\u0014`-\u0013_gO:~D\u000f\"\ti9{\u0019\"\u001bxA.\u00021\u001a7\"4^`N\u0007";
      e[31] = "\u000f\u0019~\\\f^\n\u0000(Yc\u0001\f\fw\r4R\\Q\"a\n\u0017\u0010\u000fk^\u001c\u0017\u0002\u001e";
      e[32] = "T}\u0001N&=\u0010\u007f\u0000~;*Rs\u001f\u0012\ty\u0017*H~g*Va\u0004\u000e<5\u0017nxD?=_m\u0012\u0000n6U\u0013";
      e[33] = "\u000bk%\u0014\u007f\u0006\u0019-l\u0017\u0003\u0000\n*u\u0016o2Zf(M\u0003\u0007\u001f;(\u001e2\u0002\u0006m-q";
      e[34] = "!\u00023\n@kl\u000f0E-Ҹ\u001dB.ANn`\u0011,BO";
      e[35] = "z8,\\vv 78\u0003\n~,y\bEpq0B Dv\u0018z\u007f!V:\u007f%w$Q\n$$o+\u00031$*7+?";
      e[36] = "$&u\u0000\u0013\\i+vO~Ou+E\u0017\u0006]dWhLNEd4z\n\u0007F\u0018g?KBQ{=aL\u0006 ";
      e[37] = ";\rt\u0013<+6\ru\u0019F}-\u0001 \u0011=\u00104\u001f(\b+w:\f7\u0005F $\u001br\u00148\u007f9\u00062u";
      e[38] = ",9dBln>\u007f-A\u0010h-x4@|Z~=n\u0017\u0010=0coFnb-~/'";
      e[39] = "R./;\u0001F\u0007l>gnQXs+i9\u0006\u0006$s\u0005\u0002\u0002\t{3f\u0010D@x";
      e[40] = "Y\u0004z!#R\u0003Z}eRAi\u000e,'1H\u0014].$01";
      e[41] = "DDRZ]r\u001f[\u0013U!l\u001cDNDv<D\u0017\u001b(\u0018o\u0005[VXCpDT";
      e[42] = "m\b\b\u0000O=0X\bH/7hOz\u0010W!aLE\u0006W3p4\u0013\u0001R2w\u000b\u0005\u0001@#\u000f";
      e[43] = "h\u0015\u0001{^F3\n@t\"X0\u0015\u001deu\bhGC\t\u001b[)\n\u0005y@Dh\u0005";
      e[44] = "G?O\u0011]\u0002\u001c \u000e\u001e!\u001c\u001f?S\u000fvLGm\u000bc\u0018\u001f\u0006 K\u0013C\u0000G/";
      e[45] = "QDq>\u007fCC\u00028=\u0003EP\u0005!<ow\u0007Bza; T\u0001<5{\u001fB\u0001.$\u0003";
      e[46] = "$\u0016\fXgw6PE[\u001bq%W\\ZwCr\u0017\f\u0007+\u0014x[[\u0006zj'FFF\u001b";
      e[47] = "K\u0013\\M.cYU\u0015NReJR\fO>W\u001c\u0017P\u0017c\u0000MJ\u0007FbcW\u0016V\u0012R";
      e[48] = "6'2@=\u0013m8sOA\rn'.^\u0016]6tt2x\u000ew86B#\u001167";
      e[49] = ".\u0017:FR\tc\u001a9\t?\u001a\u007f\u001a\u0007VE\u0018y\u001a*PY\u001cv=3ZR\u0019\u0012\nv\u0007Z\tq\u00180NYu#\nqTF\bp\brU?\u001cj\u001b%O\u0000\nj\t47QH*_ LN\bi\u0000K";
      e[50] = "\u0003|$\"\u007fT\u0011:m!\u0003R\u0002=t o`Tx(x<7\u0005%\u007f)3T\u001fy.}\u0003";
      e[51] = "\u000b2l$d<\u0019t%'\u0018:\ns<&t\bZ2c|%_\u000ew!/``\u0018w3>\u0018";
      e[52] = "\u0003=fkqX\u0006$0n\u001e\u0007\u0000(o:IWY~;Vw\u0011\u001c+sia\u0011\u000e:";
      e[53] = "'N+0+}\"W}5D)(J&j(\u001b\u007f\r}4{L,N;c<s:N)rD";
      e[54] = ".NFApO-\u0011\u001b\"tXN\u0016F\u001apU7\u0015\u0019G\u0013";
      e[55] = "xk\u0000]d{%;\u0000\u0015\u0004a{1rM|gt/M[|ueW\u001b\\ytbh\r\\ke\u001a";
      e[56] = "_=[\u0018x\u001b\u00120XW\u0015\b\u000e0c\u0013p\u0000\u0019\u0017V\u0000~\u0004\u0018LP\u0007lW\u001b6\u0014\u0005mg\u0003t\u0012\nv\u001e\u0000+Oi";
      e[57] = "\u000f}_MjlU#X\t\u001b~?w\tKxvB$\u000bHy\u000f";
      e[58] = "ll{ \f71<{hl*i\n`5\r?h+\t0\u0014+`(6&\u00149qP`!\u00118vov!\u0003)\u000e";
      e[59] = "<\u001e\u001enZh:RAh5Ҩ\u0002\\@f_hm\\\u0010nQ\u000f";
      e[60] = "\u0005CD;j\u0003\u0016F\u0002(ZP\t\u0000\"6'T\u0007'\u0001'7S!\u0001\u001d6;G\u0000\u001d\u00140ZP\u0015A\u001f0a]\u0015@\u0015J";
      e[61] = "\u007f?\u0010\u001f\u0017g22\u0013PzϏC \f\u0017\u001fb#*\b\u0016C\u001b,p\u0001\u0017\u001bx;p[\u0001z";
      e[62] = "?\u0013O\u0003\\5-U\u0006\u0000 82C\u001b\nwhk\u0017@fI..@\u0007Y_.<Q";
      e[63] = "hF2l2\u0015z\u0000{oN\u0013i\u0007bn\"!?E>4rv5\u00178j7\u000bf\u0015;kN";
      e[64] = "u8/iM>85,& -$5\u0012yZ/\"5?\u007fF+-\u0012&uM.I%c(E>*7%aFBx%d{Y?+'gz +140`\u001f=1&!\u0018\u0011.s*'eB,p+^)Lx*0#zN{+I0%\u0018{\"2/e[$I";
      e[65] = "\u0015Y1\u0004\u0004#H\t1Ld9\u000e\u001f?}\r:\n\u000b;B\u001b:\u0018\u001aC\u0014\u001c?\u0019\u001d|\u0002\u001c-\be";
      e[66] = "2WHFAz\u007fZK\t,icZxQT{r&\t\f\u0016:\u007fESR\u0011~\u000e";
      e[67] = "(ORF^BeBQ\t3W\u0014\u0000\u001cILWo\u0003E^O>*\u0001]HZE)XJK3";
      e[68] = "r<\n\u001f*W}pE\u0018UYuA\u001fE5\u0002q8J\u0007$^";
      e[69] = "XQdLc$]H2I\fpWUi\u0016`B\u0000\u00122K5\u0015SQt\u001ft*EQf\u000e\f";
      e[70] = "f&{9\u0001\u001899~c;\u0012h\"E\u0004R\u0005x0l;D\u0005j!\u0014";
      e[71] = "\tB\u0012^tj\u0004B\u0013T\u000e?\u0007^KTYh]\u000e\u00148a [UU\u0003l Z_";
      e[72] = "^\u0016\u0012g\u0003LLP[d\u007fJ_WBe\u0013x\u000f\u0016\u001d?C/[S_l\u0007\u0010MSM}\u007f";
      e[73] = "\u000f\f\u0011_L\u0001UR\u0016\u001b=\u0002VLk\u0004G\u0003MPM\u001fT\u0006~QS\u001eAb\u000fGLX\\\u001cPZQ\u0018=";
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
               var12 = f(1784418207517005L, 0L);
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
               var23 = f(1784418207517005L, 0L);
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
               var23 = f(1784418207517005L, 0L);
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
         if (var8 != 'U' && var8 != 'j' && var8 != 254 && var8 != 's') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/PlayerUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
