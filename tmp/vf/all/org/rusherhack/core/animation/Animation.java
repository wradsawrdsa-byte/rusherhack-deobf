package org.rusherhack.core.animation;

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
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Animation {
   private boolean P;
   private boolean м;
   private long ϔ;
   private double Ƚ;
   private boolean Ϫ;
   private long ѿ;
   private long ʍ;
   private Easing Ԏ;
   private static String[] ҁ;
   private static final long a = C_D10D50.a(-212262503676934660L, -7884673224491379004L, MethodHandles.lookup().lookupClass()).a(260482760625866L);
   private static final long[] b;
   private static final Long[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[39];
   private static final String[] f = new String[39];

   public Animation restart() {
      long var1 = a ^ 136891635092064L;
      long var10004 = 2795426036755148071L;
      var10004 = System.nanoTime();
      long var10005 = 2795143601317542990L;
      this.ʍ = var10004;
      long var10003 = 2795284893547827747L;
      this.ѿ = 0L;
      return this;
   }

   public Animation play() {
      long var1 = a ^ 64238314518976L;
      int var10003 = 5 >> 2;
      int var10005 = 5 >> 2;
      long var10004 = -7681515562702327925L;
      this.Ϫ = (boolean)var10003;
      long var10002 = -7680009798514270585L;
      var10002 = System.nanoTime();
      long var4 = -7680292507755851794L;
      this.ʍ = var10002;
      return this;
   }

   public Animation setDirection(boolean var1) {
      long var2 = a ^ 67877225249207L;
      long var10003 = 6133356695578456975L;
      this.м = var1;
      return this;
   }

   public boolean isReversed() {
      long var1 = a ^ 79791247637994L;
      long var10001 = -3367713676522342446L;
      return this.м;
   }

   public double get() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/animation/Animation.a J
      // 003: ldc2_w 95116473570762
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -476798498197943131
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/animation/Animation.λ ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnull 1d8
      // 017: ldc2_w -472971806210636927
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/core/animation/Animation.Ϫ Z
      // 020: ifeq 1d7
      // 023: goto 033
      // 026: ldc2_w -477191558307283866
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: ldc2_w -476973461391150451
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: invokestatic java/lang/System.nanoTime ()J
      // 03c: aload 0
      // 03d: ldc2_w -477255901126188060
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: getfield org/rusherhack/core/animation/Animation.ʍ J
      // 046: lsub
      // 047: lstore 4
      // 049: aload 0
      // 04a: ldc2_w -476426828684255246
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/core/animation/Animation.м Z
      // 053: aload 3
      // 054: ifnull 0a8
      // 057: ifeq 07c
      // 05a: goto 06a
      // 05d: ldc2_w -477191558307283866
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: lload 4
      // 06c: sipush 24480
      // 06f: ldc2_w 907503821708338592
      // 072: lload 1
      // 073: lxor
      // 074: invokedynamic w (IJ)J bsm=org/rusherhack/core/animation/Animation.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: lmul
      // 07a: lstore 4
      // 07c: aload 0
      // 07d: dup
      // 07e: dup
      // 07f: ldc2_w -477114592259355255
      // 082: lload 1
      // 083: pop2
      // 084: pop2
      // 085: getfield org/rusherhack/core/animation/Animation.ѿ J
      // 088: lload 4
      // 08a: ladd
      // 08b: ldc2_w -477114592259355255
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: putfield org/rusherhack/core/animation/Animation.ѿ J
      // 094: ldc2_w -477114592259355255
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: getfield org/rusherhack/core/animation/Animation.ѿ J
      // 09d: aload 0
      // 09e: ldc2_w -473339830397447628
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield org/rusherhack/core/animation/Animation.ϔ J
      // 0a7: lcmp
      // 0a8: aload 3
      // 0a9: ifnull 120
      // 0ac: ifge 0f2
      // 0af: goto 0bf
      // 0b2: ldc2_w -477191558307283866
      // 0b5: lload 1
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: ldc2_w -477114592259355255
      // 0c3: lload 1
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield org/rusherhack/core/animation/Animation.ѿ J
      // 0c9: lconst_0
      // 0ca: lcmp
      // 0cb: aload 3
      // 0cc: ifnull 120
      // 0cf: goto 0df
      // 0d2: ldc2_w -477191558307283866
      // 0d5: lload 1
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: ifgt 177
      // 0e2: goto 0f2
      // 0e5: ldc2_w -477191558307283866
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: aload 3
      // 0f4: ifnull 140
      // 0f7: goto 107
      // 0fa: ldc2_w -477191558307283866
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: ldc2_w -476935796762519391
      // 10a: lload 1
      // 10b: pop2
      // 10c: pop2
      // 10d: getfield org/rusherhack/core/animation/Animation.P Z
      // 110: goto 120
      // 113: ldc2_w -477191558307283866
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: checkcast net/minecraft/class_151
      // 11c: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11f: athrow
      // 120: ifeq 13f
      // 123: aload 0
      // 124: dup
      // 125: lconst_0
      // 126: ldc2_w -477114592259355255
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: putfield org/rusherhack/core/animation/Animation.ѿ J
      // 12f: goto 178
      // 132: ldc2_w -477191558307283866
      // 135: lload 1
      // 136: pop2
      // 137: pop2
      // 138: checkcast net/minecraft/class_151
      // 13b: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13e: athrow
      // 13f: aload 0
      // 140: bipush 3
      // 141: bipush 4
      // 142: iand
      // 143: aload 0
      // 144: dup
      // 145: ldc2_w -477114592259355255
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: getfield org/rusherhack/core/animation/Animation.ѿ J
      // 14e: lconst_0
      // 14f: aload 0
      // 150: ldc2_w -473339830397447628
      // 153: lload 1
      // 154: pop2
      // 155: pop2
      // 156: getfield org/rusherhack/core/animation/Animation.ϔ J
      // 159: ldc2_w -473258077669785176
      // 15c: lload 1
      // 15d: pop2
      // 15e: pop2
      // 15f: invokestatic org/rusherhack/core/utils/MathUtils.clamp (JJJ)J
      // 162: ldc2_w -477114592259355255
      // 165: lload 1
      // 166: pop2
      // 167: pop2
      // 168: putfield org/rusherhack/core/animation/Animation.ѿ J
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: ldc2_w -472971806210636927
      // 171: lload 1
      // 172: pop2
      // 173: pop2
      // 174: putfield org/rusherhack/core/animation/Animation.Ϫ Z
      // 177: aload 0
      // 178: ldc2_w -477114592259355255
      // 17b: lload 1
      // 17c: pop2
      // 17d: pop2
      // 17e: getfield org/rusherhack/core/animation/Animation.ѿ J
      // 181: l2d
      // 182: aload 0
      // 183: ldc2_w -473339830397447628
      // 186: lload 1
      // 187: pop2
      // 188: pop2
      // 189: getfield org/rusherhack/core/animation/Animation.ϔ J
      // 18c: l2d
      // 18d: ddiv
      // 18e: dstore 4
      // 190: aload 0
      // 191: dup
      // 192: dup_x1
      // 193: ldc2_w -477367807545523071
      // 196: lload 1
      // 197: pop2
      // 198: pop2
      // 199: getfield org/rusherhack/core/animation/Animation.Ԏ Lorg/rusherhack/core/animation/Easing;
      // 19c: dload 4
      // 19e: ldc2_w -476556504959553787
      // 1a1: lload 1
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a7: ldc2_w -476689748313327964
      // 1aa: lload 1
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast java/lang/Double
      // 1b0: invokevirtual org/rusherhack/core/animation/Easing.apply (Ljava/lang/Double;)Ljava/lang/Double;
      // 1b3: ldc2_w -473433685541991368
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual java/lang/Double.doubleValue ()D
      // 1bc: ldc2_w -476302059689959461
      // 1bf: lload 1
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: putfield org/rusherhack/core/animation/Animation.Ƚ D
      // 1c5: ldc2_w -476973461391150451
      // 1c8: lload 1
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokestatic java/lang/System.nanoTime ()J
      // 1ce: ldc2_w -477255901126188060
      // 1d1: lload 1
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: putfield org/rusherhack/core/animation/Animation.ʍ J
      // 1d7: aload 0
      // 1d8: ldc2_w -476302059689959461
      // 1db: lload 1
      // 1dc: pop2
      // 1dd: pop2
      // 1de: getfield org/rusherhack/core/animation/Animation.Ƚ D
      // 1e1: dreturn
   }

   public Animation setDuration(long var1) {
      long var3 = a ^ 32549159732487L;
      long var10002 = var1 * a<"w">(31138, 8895366242024133485L ^ var3);
      long var10003 = -1611425589001338119L;
      this.ϔ = var10002;
      return this;
   }

   public boolean isPlaying() {
      long var1 = a ^ 114712620184406L;
      long var10001 = 6914033076556195101L;
      return this.Ϫ;
   }

   public Animation() {
      long var1 = a ^ 96324121606614L;
      long var10000 = 6160382591652028601L;
      λ();
      int var10010 = 3 >> 2;
      int var10012 = 5 >> 3;
      int var10014 = 5 >> 3;
      super();
      long var10016 = 6160355714228318524L;
      long var10017 = 6159813350488893597L;
      this.Ԏ = Easing.LINEAR;
      boolean var8 = true;
      long var10015 = 6157453943188877213L;
      this.Ϫ = (boolean)var10014;
      boolean var7 = true;
      long var10013 = 6160754191827252206L;
      this.м = (boolean)var10012;
      boolean var6 = true;
      long var10011 = 6160243083865683133L;
      this.P = (boolean)var10010;
      long var10009 = 6157083660384108072L;
      this.ϔ = 0L;
      long var10007 = 6159925179531759608L;
      this.ʍ = 0L;
      long var10005 = 6160066496449634709L;
      this.ѿ = 0L;
      long var10003 = 6160876830534874055L;
      this.Ƚ = 0.0;

      try {
         var10000 = 6160145268593274671L;
         if (!Setting.ϓ()) {
            b<"ï">(new String[3], 6157346820228906778L, var1);
         }
      } catch (class_151 var4) {
         long var10001 = 6159989531007570042L;
         throw a(var4);
      }
   }

   public Animation setLoop(boolean var1) {
      long var2 = a ^ 72247631191974L;
      long var10003 = -932946216068099379L;
      this.P = var1;
      return this;
   }

   public Animation(Easing param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/animation/Animation.a J
      // 03: ldc2_w 18062566705199
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w 2632165576045826368
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/core/animation/Animation.λ ()[Ljava/lang/String;
      // 17: lload 2
      // 18: aload 1
      // 19: dup_x2
      // 1a: aload 0
      // 1b: dconst_0
      // 1c: aload 1
      // 1d: dup_x2
      // 1e: lconst_0
      // 1f: dup2
      // 20: aload 1
      // 21: dup_x2
      // 22: lconst_0
      // 23: bipush 3
      // 24: bipush 2
      // 25: ishr
      // 26: aload 1
      // 27: dup_x1
      // 28: bipush 3
      // 29: bipush 3
      // 2a: ixor
      // 2b: dup
      // 2c: aload 1
      // 2d: dup
      // 2e: dup_x2
      // 2f: invokespecial java/lang/Object.<init> ()V
      // 32: ldc2_w 2631435978663919813
      // 35: lload 4
      // 37: pop2
      // 38: pop2
      // 39: getstatic org/rusherhack/core/animation/Easing.LINEAR Lorg/rusherhack/core/animation/Easing;
      // 3c: ldc2_w 2631591391952312676
      // 3f: lload 4
      // 41: pop2
      // 42: pop2
      // 43: putfield org/rusherhack/core/animation/Animation.Ԏ Lorg/rusherhack/core/animation/Easing;
      // 46: bipush 1
      // 47: dup
      // 48: pop2
      // 49: ldc2_w 2633176736556883556
      // 4c: lload 4
      // 4e: pop2
      // 4f: pop2
      // 50: putfield org/rusherhack/core/animation/Animation.Ϫ Z
      // 53: bipush 1
      // 54: dup
      // 55: pop2
      // 56: ldc2_w 2631829228757107223
      // 59: lload 4
      // 5b: pop2
      // 5c: pop2
      // 5d: putfield org/rusherhack/core/animation/Animation.м Z
      // 60: bipush 1
      // 61: dup
      // 62: pop2
      // 63: ldc2_w 2631460650308371780
      // 66: lload 4
      // 68: pop2
      // 69: pop2
      // 6a: putfield org/rusherhack/core/animation/Animation.P Z
      // 6d: ldc2_w 2633230297736155089
      // 70: lload 4
      // 72: pop2
      // 73: pop2
      // 74: putfield org/rusherhack/core/animation/Animation.ϔ J
      // 77: ldc2_w 2631567448480677377
      // 7a: lload 4
      // 7c: pop2
      // 7d: pop2
      // 7e: putfield org/rusherhack/core/animation/Animation.ʍ J
      // 81: ldc2_w 2631707614860808300
      // 84: lload 4
      // 86: pop2
      // 87: pop2
      // 88: putfield org/rusherhack/core/animation/Animation.ѿ J
      // 8b: ldc2_w 2631952812340494910
      // 8e: lload 4
      // 90: pop2
      // 91: pop2
      // 92: putfield org/rusherhack/core/animation/Animation.Ƚ D
      // 95: ldc2_w 2631591391952312676
      // 98: lload 4
      // 9a: pop2
      // 9b: pop2
      // 9c: putfield org/rusherhack/core/animation/Animation.Ԏ Lorg/rusherhack/core/animation/Easing;
      // 9f: sipush 7075
      // a2: ldc2_w 7148023802405567559
      // a5: lload 4
      // a7: lxor
      // a8: invokedynamic w (IJ)J bsm=org/rusherhack/core/animation/Animation.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: lmul
      // ae: ldc2_w 2633230297736155089
      // b1: lload 4
      // b3: pop2
      // b4: pop2
      // b5: putfield org/rusherhack/core/animation/Animation.ϔ J
      // b8: astore 6
      // ba: aload 6
      // bc: ifnonnull fa
      // bf: ldc2_w 2632045078748709778
      // c2: lload 4
      // c4: pop2
      // c5: pop2
      // c6: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // c9: ifeq ef
      // cc: goto dd
      // cf: ldc2_w 2631766988313502083
      // d2: lload 4
      // d4: pop2
      // d5: pop2
      // d6: checkcast net/minecraft/class_151
      // d9: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // dc: athrow
      // dd: bipush 0
      // de: goto f0
      // e1: ldc2_w 2631766988313502083
      // e4: lload 4
      // e6: pop2
      // e7: pop2
      // e8: checkcast net/minecraft/class_151
      // eb: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ee: athrow
      // ef: bipush 1
      // f0: ldc2_w 2633082258663234001
      // f3: lload 4
      // f5: pop2
      // f6: pop2
      // f7: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // fa: return
   }

   public Animation setTween(Easing var1) {
      long var2 = a ^ 134584346528569L;
      long var10003 = -6371713419841725838L;
      this.Ԏ = var1;
      return this;
   }

   public Animation reverse() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/animation/Animation.a J
      // 03: ldc2_w 101746943158179
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 795756426822762188
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/animation/Animation.λ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 795569613172043163
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/core/animation/Animation.м Z
      // 1d: aload 3
      // 1e: ifnull 4b
      // 21: ifne 4a
      // 24: goto 34
      // 27: ldc2_w 795350176876105231
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast net/minecraft/class_151
      // 30: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33: athrow
      // 34: bipush 4
      // 35: bipush 5
      // 36: ixor
      // 37: dup
      // 38: dup
      // 39: pop2
      // 3a: goto 4e
      // 3d: ldc2_w 795350176876105231
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: bipush 0
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: ldc2_w 795569613172043163
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: putfield org/rusherhack/core/animation/Animation.м Z
      // 57: aload 0
      // 58: areturn
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/animation/Animation.a J
      // 03: ldc2_w 35282590514586
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 3
      // 0f: dup
      // 10: ishl
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 3
      // 14: bipush 5
      // 15: ixor
      // 16: bipush 4
      // 17: ishl
      // 18: bipush 3
      // 19: bipush 5
      // 1a: iand
      // 1b: dup
      // 1c: ishl
      // 1d: ixor
      // 1e: aload 5
      // 20: checkcast java/lang/String
      // 23: dup
      // 24: astore 5
      // 26: ldc2_w 5854487144412586022
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual java/lang/String.length ()I
      // 2f: dup
      // 30: newarray 5
      // 32: bipush 1
      // 33: dup
      // 34: pop2
      // 35: swap
      // 36: bipush 3
      // 37: bipush 1
      // 38: ishr
      // 39: isub
      // 3a: dup_x2
      // 3b: istore 0
      // 3c: astore 3
      // 3d: istore 6
      // 3f: dup_x2
      // 40: pop
      // 41: istore 4
      // 43: pop
      // 44: iflt 98
      // 47: aload 3
      // 48: aload 5
      // 4a: iload 0
      // 4b: dup_x1
      // 4c: ldc2_w 5850993130724915837
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual java/lang/String.charAt (I)C
      // 55: iinc 0 -1
      // 58: iload 4
      // 5a: ixor
      // 5b: i2c
      // 5c: castore
      // 5d: iload 0
      // 5e: iflt 98
      // 61: goto 71
      // 64: ldc2_w 5850415998395470902
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: aload 3
      // 72: aload 5
      // 74: iload 0
      // 75: iinc 0 -1
      // 78: dup_x1
      // 79: ldc2_w 5850993130724915837
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/String.charAt (I)C
      // 82: iload 6
      // 84: ixor
      // 85: i2c
      // 86: castore
      // 87: iload 0
      // 88: goto 44
      // 8b: ldc2_w 5850415998395470902
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/core/animation/Animation.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: new java/lang/String
      // 9b: dup
      // 9c: aload 3
      // 9d: invokespecial java/lang/String.<init> ([C)V
      // a0: areturn
   }

   public static void Ϣ(String[] var0) {
      ҁ = var0;
   }

   public static String[] λ() {
      return ҁ;
   }

   static {
      long var11 = a ^ 91278246777370L;
      a();
      String[] var10000 = new String[3];
      b<"ï">(var10000, -90266811443227434L, var11);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "¨~ÇÇ\u0000ä¥E<Ü\b\u0092ÌI!Ï\"°gi\u008dùÆ\u0084";
      int var5 = "¨~ÇÇ\u0000ä¥E<Ü\b\u0092ÌI!Ï\"°gi\u008dùÆ\u0084".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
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
         byte var15 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      b = var6;
      c = new Long[3];
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 871;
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
            throw new RuntimeException("org/rusherhack/core/animation/Animation", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/core/animation/Animation" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 19;
               case 1 -> 52;
               case 2 -> 45;
               case 3 -> 25;
               case 4 -> 56;
               case 5 -> 34;
               case 6 -> 43;
               case 7 -> 26;
               case 8 -> 39;
               case 9 -> 17;
               case 10 -> 46;
               case 11 -> 16;
               case 12 -> 4;
               case 13 -> 40;
               case 14 -> 32;
               case 15 -> 0;
               case 16 -> 36;
               case 17 -> 49;
               case 18 -> 31;
               case 19 -> 63;
               case 20 -> 12;
               case 21 -> 8;
               case 22 -> 48;
               case 23 -> 54;
               case 24 -> 50;
               case 25 -> 41;
               case 26 -> 23;
               case 27 -> 61;
               case 28 -> 14;
               case 29 -> 15;
               case 30 -> 30;
               case 31 -> 38;
               case 32 -> 7;
               case 33 -> 37;
               case 34 -> 10;
               case 35 -> 60;
               case 36 -> 9;
               case 37 -> 47;
               case 38 -> 29;
               case 39 -> 21;
               case 40 -> 22;
               case 41 -> 55;
               case 42 -> 42;
               case 43 -> 5;
               case 44 -> 53;
               case 45 -> 35;
               case 46 -> 18;
               case 47 -> 44;
               case 48 -> 62;
               case 49 -> 28;
               case 50 -> 11;
               case 51 -> 33;
               case 52 -> 1;
               case 53 -> 2;
               case 54 -> 58;
               case 55 -> 59;
               case 56 -> 20;
               case 57 -> 51;
               case 58 -> 13;
               case 59 -> 24;
               case 60 -> 57;
               case 61 -> 6;
               case 62 -> 27;
               default -> 3;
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

   private static void a() {
      e[0] = "=\u0000B\u0003\u0015v6\u000fSLhc$\u0015Q\u000f";
      e[1] = long.class;
      f[1] = "java/lang/Long";
      e[2] = "'N(\nnW;T*VtC+WaGsP-\u0012.JuO)H&Kr\f\tR&I}V!S!";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "8l\u0018\u0002?\\$v\u001a^%H4uQO\"[20\fI9]>p\u0018\u0002\u001eL#j\u0016B*";
      e[5] = double.class;
      f[5] = "java/lang/Double";
      e[6] = "N\u007fW\u0004N_;_\\\u000b_\u0010FGO\fVY.";
      e[7] = "B+\u0002`\u0001A^1\u0000<\u001bUN2K-\u001cFHw\u0004 \u001aYL-\f!\u001d\u001ah8\u0016'\u001dS";
      e[8] = "I\u0018i&.OI\u0018~z\"@SS~d\"UT\",=r";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = "^\u001dXN!5+=SA0zV%@F93>";
      e[11] = "'x\\'jp,wMh\u0017h?pD!";
      e[12] = int.class;
      f[12] = "java/lang/Integer";
      e[13] = char.class;
      f[13] = "java/lang/Character";
      e[14] = "a,3'<>j#\"hV=~/)#";
      e[15] = "\u0018\by\u0014\na\u0004\u0012{H\u0010u\u0014\u00110Y\u0017f\u0012TkN\u0011x\u0004TS[\f|\"\u000ewV\u000b";
      e[16] = "P\u000b>\t1L[\u0004/FPBP\u000f+\u001c";
      e[17] = "{DI\u0006$\u0014;\u0016V\u0016\u0014јB\u0013ZK$\u0013{\u0019\u000fJ+";
      e[18] = "ue jvo+2gwOԀNfs!\u007f~wl& p\u0001";
      e[19] = "sIws\u007fF3\u001bhcOȋJ\u001fht._(A;`)";
      e[20] = "\u0005*9\f_NEx&\u001co΅<x{O\u0016V\u0000+u\b\u00136";
      e[21] = "z#5\u000f!Pyv$\f\u001fZ?62D\u001f\u0002<*=Tg\u000e,\u007f15.H#%7M\"Xv)V";
      e[22] = ".7\u00125O$ep\u00162)v~b\u0012\u001cU\u001d.z\biDoej\u001ae),{4\u000biIlur\u0003U";
      e[23] = "%HK,b1)X\u001e \u00037}WR*D'\u0014\bM<b(vV\u001e(eI%HK,b1)X\u001e \u0003";
      e[24] = "!\u0016\u007fLxO\u007fA8QAϺ\u001a\u0015,\u0007q^#\u001fy\u0006~!";
      e[25] = ">ek=rgf;fTe?f;H5f;\u0000e($;4f5d22V";
      e[26] = "\b@[s\u0018SH\u0012Dc(s1\u0017H>\u0018T\b\u001d\u001d?\u0017";
      e[27] = "av{$8fb#j'\u0006A\u001d]UW\\\u0005av{$8fb#j'";
      e[28] = "`+~PS& ya@c\u0558Y{nOY`:x;^Z";
      e[29] = "\u001d;i_\u0011\u0007]ivO!˺$o(S\u0019\u001dB?dE\u0010";
      e[30] = "\u001d;`2v5]i\u007f\"F$$kc\u007fy.Aje~)M\u0019(,q%(\u0018.-!F";
      e[31] = "\u0016}\u0014\u0003P\u001dV/\u000b\u0013`В/)U\u000fX\u0007Iy\u0019\u0019Q";
      e[32] = "vkM\u007f@l=,Ix&1+1XcFUv&W#K'=6E/&";
      e[33] = "5gQc\u0005:u5Ns5Ψ\f5\u0013 L\"0f\u001dgIB2tGaE==wHb5";
      e[34] = "*rtXS,j kHcζ\u0013%g\u0015S+*/2\u0014\\";
      e[35] = "\u001d,=\u0016p|C{z\u000bIǶ&/n]ym\u001f%;\\v\u0012\u0018kk\u00129m\u0017hd\u0011I";
      e[36] = "+9\"(0>')w$Q*}?,'<\u0018s&;.Q}x9'\"3#+- C";
      e[37] = "_\u001d\u0010>\u0000E\u001fO\u000f.0ϡfIQ2\b_\u0000\u0019\u001d$\u0001";
      e[38] = "r<xs<Dp'f!DI\u007f)fhD\u001b'0;r\"Kk&2\u0010}\u001ekxav-R}q\u0003)xR#\"ey4D*@:,4\u001ay&j`\"\u0013\u001b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1151054679023810L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1151054679023810L, 0L);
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
               var23 = b(1151054679023810L, 0L);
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
         if (var8 != 'R' && var8 != 228 && var8 != 'j' && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 239) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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
         throw new RuntimeException("org/rusherhack/core/animation/Animation" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
