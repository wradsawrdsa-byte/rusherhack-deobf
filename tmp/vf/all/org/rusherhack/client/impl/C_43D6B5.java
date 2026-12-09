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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.local.LocalAccess;

public final class C_43D6B5 extends TextFieldComponent {
   private static final long c = C_D10D50.a(669066194102016482L, -3274772331239520225L, MethodHandles.lookup().lookupClass()).a(166136452407382L);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g = new HashMap(13);
   private static final Object[] j = new Object[21];
   private static final String[] k = new String[21];

   public C_43D6B5(C_4DBC7D var1, Window var2, String var3, double var4) {
      super(var2, var3, var4);
      this.Τ = var1;
   }

   private void Դ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_43D6B5.c J
      // 03: ldc2_w 30056435779985
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5526429549278816923
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4DBC7D.ę ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 5528062448077980562
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 1c: iload 3
      // 1d: ifne c5
      // 20: ldc2_w 5527817184329242743
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: getfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 29: aload 0
      // 2a: ldc2_w 5528062448077980562
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 33: ldc2_w 5526305872638097031
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: getfield org/rusherhack/client/impl/C_4DBC7D.ɜ Ljava/util/List;
      // 3c: ldc2_w 5526212219145718118
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: invokeinterface java/util/List.size ()I 1
      // 47: if_icmpge bb
      // 4a: goto 5a
      // 4d: ldc2_w 5527647204313454409
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: aload 0
      // 5b: ldc2_w 5528062448077980562
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 64: ldc2_w 5526378667042492475
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: getfield org/rusherhack/client/impl/C_4DBC7D.Ê Lorg/rusherhack/client/impl/C_43D6B5;
      // 6d: aload 0
      // 6e: ldc2_w 5528062448077980562
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 77: ldc2_w 5526305872638097031
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: getfield org/rusherhack/client/impl/C_4DBC7D.ɜ Ljava/util/List;
      // 80: aload 0
      // 81: ldc2_w 5528062448077980562
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 8a: ldc2_w 5527817184329242743
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: getfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 93: ldc2_w 5526010395087639079
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 9e: checkcast java/lang/String
      // a1: ldc2_w 5527716997534052365
      // a4: lload 1
      // a5: pop2
      // a6: pop2
      // a7: checkcast java/lang/String
      // aa: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // ad: return
      // ae: ldc2_w 5527647204313454409
      // b1: lload 1
      // b2: pop2
      // b3: pop2
      // b4: checkcast net/minecraft/class_151
      // b7: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ba: athrow
      // bb: aload 0
      // bc: ldc2_w 5528062448077980562
      // bf: lload 1
      // c0: pop2
      // c1: pop2
      // c2: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // c5: ldc2_w 5526378667042492475
      // c8: lload 1
      // c9: pop2
      // ca: pop2
      // cb: getfield org/rusherhack/client/impl/C_4DBC7D.Ê Lorg/rusherhack/client/impl/C_43D6B5;
      // ce: ldc ""
      // d0: ldc2_w 5527716997534052365
      // d3: lload 1
      // d4: pop2
      // d5: pop2
      // d6: checkcast java/lang/String
      // d9: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // dc: return
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_43D6B5.c J
      // 003: ldc2_w 97569101114896
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3112147381790772506
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_4DBC7D.ę ()Z
      // 013: istore 6
      // 015: aload 0
      // 016: iload 2
      // 017: istore 0
      // 018: astore 2
      // 019: aload 2
      // 01a: dup
      // 01b: iload 1
      // 01c: iload 0
      // 01d: iload 3
      // 01e: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.keyTyped (III)Z
      // 021: istore 0
      // 022: ldc2_w 3113918544181208083
      // 025: lload 4
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 02c: ldc2_w 3112024735673667846
      // 02f: lload 4
      // 031: pop2
      // 032: pop2
      // 033: getfield org/rusherhack/client/impl/C_4DBC7D.ɜ Ljava/util/List;
      // 036: ldc2_w 3113859857299252072
      // 039: lload 4
      // 03b: pop2
      // 03c: pop2
      // 03d: invokeinterface java/util/List.isEmpty ()Z 1
      // 042: iload 6
      // 044: ifne 06c
      // 047: ifeq 06b
      // 04a: goto 05b
      // 04d: ldc2_w 3114070038265049288
      // 050: lload 4
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: iload 0
      // 05c: ireturn
      // 05d: ldc2_w 3114070038265049288
      // 060: lload 4
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: iload 1
      // 06c: sipush 3793
      // 06f: ldc2_w 6603648991641337981
      // 072: lload 4
      // 074: lxor
      // 075: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_43D6B5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: bipush 1
      // 07b: dup
      // 07c: pop2
      // 07d: iload 6
      // 07f: ifne 13f
      // 082: if_icmpne 117
      // 085: goto 096
      // 088: ldc2_w 3114070038265049288
      // 08b: lload 4
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 2
      // 097: ldc2_w 3113918544181208083
      // 09a: lload 4
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 0a1: ldc2_w 3114102365260611574
      // 0a4: lload 4
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 0ab: iload 6
      // 0ad: ifne 118
      // 0b0: goto 0c1
      // 0b3: ldc2_w 3114070038265049288
      // 0b6: lload 4
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: ifle 117
      // 0c4: goto 0d5
      // 0c7: ldc2_w 3114070038265049288
      // 0ca: lload 4
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: iload 0
      // 0d6: aload 2
      // 0d7: dup
      // 0d8: ldc2_w 3113918544181208083
      // 0db: lload 4
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 0e2: dup
      // 0e3: ldc2_w 3114102365260611574
      // 0e6: lload 4
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: getfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 0ed: bipush 2
      // 0ee: bipush 3
      // 0ef: ixor
      // 0f0: dup
      // 0f1: dup
      // 0f2: pop2
      // 0f3: isub
      // 0f4: ldc2_w 3114102365260611574
      // 0f7: lload 4
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: putfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 0fe: ldc2_w 3114198098265205809
      // 101: lload 4
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual org/rusherhack/client/impl/C_43D6B5.Դ ()V
      // 108: ireturn
      // 109: ldc2_w 3114070038265049288
      // 10c: lload 4
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: iload 1
      // 118: iload 6
      // 11a: ifne 1e6
      // 11d: sipush 2122
      // 120: ldc2_w 2345378841355486951
      // 123: lload 4
      // 125: lxor
      // 126: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_43D6B5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: bipush 1
      // 12c: dup
      // 12d: pop2
      // 12e: goto 13f
      // 131: ldc2_w 3114070038265049288
      // 134: lload 4
      // 136: pop2
      // 137: pop2
      // 138: checkcast net/minecraft/class_151
      // 13b: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13e: athrow
      // 13f: if_icmpne 1e5
      // 142: aload 2
      // 143: ldc2_w 3113918544181208083
      // 146: lload 4
      // 148: pop2
      // 149: pop2
      // 14a: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 14d: ldc2_w 3114102365260611574
      // 150: lload 4
      // 152: pop2
      // 153: pop2
      // 154: getfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 157: iload 6
      // 159: ifne 1e6
      // 15c: goto 16d
      // 15f: ldc2_w 3114070038265049288
      // 162: lload 4
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: aload 2
      // 16e: ldc2_w 3113918544181208083
      // 171: lload 4
      // 173: pop2
      // 174: pop2
      // 175: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 178: ldc2_w 3112024735673667846
      // 17b: lload 4
      // 17d: pop2
      // 17e: pop2
      // 17f: getfield org/rusherhack/client/impl/C_4DBC7D.ɜ Ljava/util/List;
      // 182: ldc2_w 3112074551541624551
      // 185: lload 4
      // 187: pop2
      // 188: pop2
      // 189: invokeinterface java/util/List.size ()I 1
      // 18e: if_icmpge 1e5
      // 191: goto 1a2
      // 194: ldc2_w 3114070038265049288
      // 197: lload 4
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast net/minecraft/class_151
      // 19e: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a1: athrow
      // 1a2: aload 2
      // 1a3: dup
      // 1a4: ldc2_w 3113918544181208083
      // 1a7: lload 4
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getfield org/rusherhack/client/impl/C_43D6B5.Τ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 1ae: dup
      // 1af: ldc2_w 3114102365260611574
      // 1b2: lload 4
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: getfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 1b9: bipush 2
      // 1ba: bipush 3
      // 1bb: ixor
      // 1bc: dup
      // 1bd: dup
      // 1be: pop2
      // 1bf: iadd
      // 1c0: ldc2_w 3114102365260611574
      // 1c3: lload 4
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: putfield org/rusherhack/client/impl/C_4DBC7D.ӽ I
      // 1ca: ldc2_w 3114198098265205809
      // 1cd: lload 4
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokevirtual org/rusherhack/client/impl/C_43D6B5.Դ ()V
      // 1d4: goto 1e5
      // 1d7: ldc2_w 3114070038265049288
      // 1da: lload 4
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/C_43D6B5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: iload 0
      // 1e6: ireturn
   }

   static {
      c();
      long var0 = c ^ 134165473352731L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "ö~Þ\u0013D\b]*\u008fF\u0018Ïëê\b\n";
      int var7 = "ö~Þ\u0013D\b]*\u008fF\u0018Ïëê\b\n".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)((int)(var10 >>> 56)),
               (byte)((int)(var10 >>> 48)),
               (byte)((int)(var10 >>> 40)),
               (byte)((int)(var10 >>> 32)),
               (byte)((int)(var10 >>> 24)),
               (byte)((int)(var10 >>> 16)),
               (byte)((int)(var10 >>> 8)),
               (byte)((int)var10)
            }
         );
         long var10004 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      e = var8;
      f = new Integer[2];
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9625;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_43D6B5", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_43D6B5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 32;
               case 2 -> 3;
               case 3 -> 14;
               case 4 -> 24;
               case 5 -> 46;
               case 6 -> 11;
               case 7 -> 9;
               case 8 -> 26;
               case 9 -> 38;
               case 10 -> 13;
               case 11 -> 33;
               case 12 -> 16;
               case 13 -> 57;
               case 14 -> 54;
               case 15 -> 4;
               case 16 -> 53;
               case 17 -> 2;
               case 18 -> 52;
               case 19 -> 28;
               case 20 -> 49;
               case 21 -> 15;
               case 22 -> 51;
               case 23 -> 17;
               case 24 -> 55;
               case 25 -> 10;
               case 26 -> 29;
               case 27 -> 36;
               case 28 -> 42;
               case 29 -> 35;
               case 30 -> 20;
               case 31 -> 56;
               case 32 -> 44;
               case 33 -> 61;
               case 34 -> 30;
               case 35 -> 50;
               case 36 -> 1;
               case 37 -> 34;
               case 38 -> 23;
               case 39 -> 43;
               case 40 -> 39;
               case 41 -> 5;
               case 42 -> 62;
               case 43 -> 31;
               case 44 -> 19;
               case 45 -> 40;
               case 46 -> 37;
               case 47 -> 58;
               case 48 -> 63;
               case 49 -> 47;
               case 50 -> 27;
               case 51 -> 45;
               case 52 -> 18;
               case 53 -> 0;
               case 54 -> 25;
               case 55 -> 21;
               case 56 -> 8;
               case 57 -> 12;
               case 58 -> 41;
               case 59 -> 48;
               case 60 -> 59;
               case 61 -> 22;
               case 62 -> 7;
               default -> 60;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      j[0] = "Rw5=NlNm7aTx^n|pPpXk&=UtMi|π";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = ",F\u001dh_=2N\u0007'=!5S";
      j[3] = "e?f$3cn0wkRme;s1";
      j[4] = "\u0012 Q\u0001cN\u000e:S]yZ\u001e9\u0018L}R\u0018<B\u0001xV\r>\u0018ұ";
      j[5] = "yv\u001bn_\fel\u00192E\u0018uoR#A\u0010sj\bnL\t\u007f*\t)\u0003\u000e\u007fj\u0018/ZWuk\u00124H\u0017b*\u001f/@\tyj\u0019.YWBa\u00044k\u0010sh\u0018\u0003B\u0014fk\u0012%C\r";
      j[6] = "\u0014\u001ePN]'\u001f\u0011A\u0001 ?\f\u0016HH";
      j[7] = void.class;
      k[7] = "java/lang/Void";
      j[8] = "z@3H`uz@$\u0014lz`\u000b$\nlogzvS<";
      j[9] = boolean.class;
      k[9] = "java/lang/Boolean";
      j[10] = "\u00117(2\\TI%l8c^S\u00010q\u001fN(r>3]^\u0016+hyZ?";
      j[11] = "Y\u001cU\r,\u0002_YH\u000eWόbLU\b/\u0012\u0018\u001bD\f";
      j[12] = "\u000ek\u0007w{aQx\fqKqXh)}/wX\u0014Ku/7Ge\u0010)s{5)\u0017ove\fdOr1\n";
      j[13] = "}iH.P\u0002{,U-+\nFh\u0014(D\t<9IbO`xjR=B\u001a)7\u00186+";
      j[14] = "KRQ|\u0004e\u001cCU\u0004҃\u001f\u001d\bRtI$GO\u00158";
      j[15] = "qxV\u0002,<w=K\u0001WբJzV\u0005j1s7\u000e\u0018-^";
      j[16] = "\u00074R_\n\\P%V'Ȭ&Q/V\u001cGM\t=\u0012\u0016";
      j[17] = ",jHEmAtx\fORQtcX~k\u0010oa\nE1W(-5";
      j[18] = "\u0004\u001a2z`\u000eS\u000b6\u0002ătU\u0011q<sJ\fG;;\u0012";
      j[19] = "4epAHuctt9ø\u000f`:iEAmf\u007ftF";
      j[20] = "HW\u0018?\rl\u0010E\\52h\u001cPe=\b}\u0001\u0013^gO:M,_gKw\u000f\u001cT~Yyq";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = j(261653301913279L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(261653301913279L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = j(261653301913279L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 'v' && var8 != 248 && var8 != 'F') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_43D6B5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
