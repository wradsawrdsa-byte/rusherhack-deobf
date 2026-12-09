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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_B2AA74 extends Command {
   private static final class_2561 У;
   private static final long b = C_D10D50.a(-5713999872349479252L, -6189005911263428194L, MethodHandles.lookup().lookupClass()).a(37523578426287L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[75];
   private static final String[] i = new String[75];

   private class_2561 ȁ(C_86EDD6 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_B2AA74.b J
      // 003: ldc2_w 48465056038723
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -6805030206962988170
      // 00f: lload 3
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 015: ldc2_w -6803099552259819888
      // 018: lload 3
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 01e: ldc2_w -6807073784946108721
      // 021: lload 3
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual org/rusherhack/client/C_D4316F.ҁ ()Lorg/rusherhack/client/impl/C_5BB6CC;
      // 027: ldc2_w -6805992266170664761
      // 02a: lload 3
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/client/impl/C_5BB6CC.ƣ ()Ljava/util/Collection;
      // 030: aload 0
      // 031: ldc2_w -6805507313593949471
      // 034: lload 3
      // 035: pop2
      // 036: pop2
      // 037: invokeinterface java/util/Collection.contains (Ljava/lang/Object;)Z 2
      // 03c: istore 7
      // 03e: astore 5
      // 040: new java/lang/StringBuilder
      // 043: dup
      // 044: aload 0
      // 045: ldc2_w -6806906512417805096
      // 048: lload 3
      // 049: pop2
      // 04a: pop2
      // 04b: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ž ()Ljava/lang/String;
      // 04e: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 051: astore 6
      // 053: iload 2
      // 054: ifne 0c9
      // 057: aload 0
      // 058: ldc2_w -6802908714857388345
      // 05b: lload 3
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/client/impl/C_86EDD6.ģ ()Ljava/lang/String;
      // 061: aload 5
      // 063: ifnull 0d4
      // 066: goto 076
      // 069: ldc2_w -6803153863694105544
      // 06c: lload 3
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast net/minecraft/class_151
      // 072: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 075: athrow
      // 076: ifnull 0c9
      // 079: goto 089
      // 07c: ldc2_w -6803153863694105544
      // 07f: lload 3
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: aload 6
      // 08b: ldc "4"
      // 08d: ldc2_w -6803474912989834990
      // 090: lload 3
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/String
      // 096: ldc2_w -6806969450673016293
      // 099: lload 3
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast java/lang/String
      // 09f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a2: aload 0
      // 0a3: ldc2_w -6802908714857388345
      // 0a6: lload 3
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/client/impl/C_86EDD6.ģ ()Ljava/lang/String;
      // 0ac: ldc2_w -6806969450673016293
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast java/lang/String
      // 0b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b8: pop
      // 0b9: goto 0c9
      // 0bc: ldc2_w -6803153863694105544
      // 0bf: lload 3
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 6
      // 0cb: ldc2_w -6806649296722541048
      // 0ce: lload 3
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d4: ldc2_w -6805592151636359379
      // 0d7: lload 3
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/String
      // 0dd: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0e0: astore 6
      // 0e2: aload 0
      // 0e3: ldc2_w -6806050627487953710
      // 0e6: lload 3
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ţ ()Ljava/lang/String;
      // 0ec: aload 5
      // 0ee: ifnull 11e
      // 0f1: ifnull 17b
      // 0f4: goto 104
      // 0f7: ldc2_w -6803153863694105544
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 0
      // 105: ldc2_w -6806050627487953710
      // 108: lload 3
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ţ ()Ljava/lang/String;
      // 10e: goto 11e
      // 111: ldc2_w -6803153863694105544
      // 114: lload 3
      // 115: pop2
      // 116: pop2
      // 117: checkcast net/minecraft/class_151
      // 11a: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11d: athrow
      // 11e: ldc2_w -6803397526354836762
      // 121: lload 3
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual java/lang/String.isBlank ()Z
      // 127: ifne 17b
      // 12a: aload 6
      // 12c: ldc2_w -6802988817243858503
      // 12f: lload 3
      // 130: pop2
      // 131: pop2
      // 132: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 135: new net/minecraft/class_2558$class_10608
      // 138: dup
      // 139: aload 0
      // 13a: ldc2_w -6806050627487953710
      // 13d: lload 3
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ţ ()Ljava/lang/String;
      // 143: ldc2_w -6809258810556684400
      // 146: lload 3
      // 147: pop2
      // 148: pop2
      // 149: checkcast java/lang/String
      // 14c: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 14f: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 152: ldc2_w -6805475037015831716
      // 155: lload 3
      // 156: pop2
      // 157: pop2
      // 158: checkcast net/minecraft/class_2558
      // 15b: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 15e: ldc2_w -6805701332775156361
      // 161: lload 3
      // 162: pop2
      // 163: pop2
      // 164: checkcast net/minecraft/class_2583
      // 167: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 16a: pop
      // 16b: goto 17b
      // 16e: ldc2_w -6803153863694105544
      // 171: lload 3
      // 172: pop2
      // 173: pop2
      // 174: checkcast net/minecraft/class_151
      // 177: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17a: athrow
      // 17b: aload 6
      // 17d: iload 7
      // 17f: ifeq 19b
      // 182: ldc2_w -6806778491717387315
      // 185: lload 3
      // 186: pop2
      // 187: pop2
      // 188: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 18b: goto 1a4
      // 18e: ldc2_w -6803153863694105544
      // 191: lload 3
      // 192: pop2
      // 193: pop2
      // 194: checkcast net/minecraft/class_151
      // 197: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19a: athrow
      // 19b: ldc2_w -6802734243844726139
      // 19e: lload 3
      // 19f: pop2
      // 1a0: pop2
      // 1a1: getstatic net/minecraft/class_124.field_1060 Lnet/minecraft/class_124;
      // 1a4: ldc2_w -6806432046404947907
      // 1a7: lload 3
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_124
      // 1ad: invokevirtual net/minecraft/class_5250.method_27692 (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
      // 1b0: aload 5
      // 1b2: ifnull 1dc
      // 1b5: pop
      // 1b6: iload 2
      // 1b7: ifeq 1dd
      // 1ba: goto 1ca
      // 1bd: ldc2_w -6803153863694105544
      // 1c0: lload 3
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast net/minecraft/class_151
      // 1c6: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c9: athrow
      // 1ca: aload 6
      // 1cc: goto 1dc
      // 1cf: ldc2_w -6803153863694105544
      // 1d2: lload 3
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: checkcast net/minecraft/class_151
      // 1d8: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1db: athrow
      // 1dc: areturn
      // 1dd: aload 0
      // 1de: aload 5
      // 1e0: ifnull 276
      // 1e3: ldc2_w -6802791236446724609
      // 1e6: lload 3
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ӎ ()Ljava/lang/String;
      // 1ec: ifnull 275
      // 1ef: goto 1ff
      // 1f2: ldc2_w -6803153863694105544
      // 1f5: lload 3
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast net/minecraft/class_151
      // 1fb: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fe: athrow
      // 1ff: aload 0
      // 200: aload 5
      // 202: ifnull 276
      // 205: goto 215
      // 208: ldc2_w -6803153863694105544
      // 20b: lload 3
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast net/minecraft/class_151
      // 211: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 214: athrow
      // 215: ldc2_w -6802791236446724609
      // 218: lload 3
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ӎ ()Ljava/lang/String;
      // 21e: ldc2_w -6803397526354836762
      // 221: lload 3
      // 222: pop2
      // 223: pop2
      // 224: invokevirtual java/lang/String.isBlank ()Z
      // 227: ifne 275
      // 22a: goto 23a
      // 22d: ldc2_w -6803153863694105544
      // 230: lload 3
      // 231: pop2
      // 232: pop2
      // 233: checkcast net/minecraft/class_151
      // 236: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 239: athrow
      // 23a: aload 6
      // 23c: aload 0
      // 23d: ldc2_w -6802791236446724609
      // 240: lload 3
      // 241: pop2
      // 242: pop2
      // 243: invokevirtual org/rusherhack/client/impl/C_86EDD6.Ӎ ()Ljava/lang/String;
      // 246: sipush 21608
      // 249: ldc2_w 5388115131698232557
      // 24c: lload 3
      // 24d: lxor
      // 24e: pop2
      // 24f: pop
      // 250: ldc "\\n  Description: "
      // 252: swap
      // 253: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 258: ldc2_w -6805005794630716761
      // 25b: lload 3
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast java/lang/String
      // 261: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 264: pop
      // 265: goto 275
      // 268: ldc2_w -6803153863694105544
      // 26b: lload 3
      // 26c: pop2
      // 26d: pop2
      // 26e: checkcast net/minecraft/class_151
      // 271: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 274: athrow
      // 275: aload 0
      // 276: ldc2_w -6802881782267093563
      // 279: lload 3
      // 27a: pop2
      // 27b: pop2
      // 27c: invokevirtual org/rusherhack/client/impl/C_86EDD6.ƙ ()[Ljava/lang/String;
      // 27f: aload 5
      // 281: ifnull 2b1
      // 284: ifnull 30e
      // 287: goto 297
      // 28a: ldc2_w -6803153863694105544
      // 28d: lload 3
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: aload 0
      // 298: ldc2_w -6802881782267093563
      // 29b: lload 3
      // 29c: pop2
      // 29d: pop2
      // 29e: invokevirtual org/rusherhack/client/impl/C_86EDD6.ƙ ()[Ljava/lang/String;
      // 2a1: goto 2b1
      // 2a4: ldc2_w -6803153863694105544
      // 2a7: lload 3
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast net/minecraft/class_151
      // 2ad: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b0: athrow
      // 2b1: arraylength
      // 2b2: ifle 30e
      // 2b5: aload 6
      // 2b7: sipush 23507
      // 2ba: ldc2_w 8053026139424600916
      // 2bd: lload 3
      // 2be: lxor
      // 2bf: pop2
      // 2c0: pop
      // 2c1: ldc ", "
      // 2c3: ldc2_w -6805412038188131342
      // 2c6: lload 3
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: checkcast java/lang/String
      // 2cc: aload 0
      // 2cd: ldc2_w -6802881782267093563
      // 2d0: lload 3
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: invokevirtual org/rusherhack/client/impl/C_86EDD6.ƙ ()[Ljava/lang/String;
      // 2d6: ldc2_w -6805326466454023330
      // 2d9: lload 3
      // 2da: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: sipush 24881
      // 2e2: ldc2_w 6335212877608946110
      // 2e5: lload 3
      // 2e6: lxor
      // 2e7: pop2
      // 2e8: pop
      // 2e9: ldc "\\n  Authors: "
      // 2eb: swap
      // 2ec: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 2f1: ldc2_w -6805005794630716761
      // 2f4: lload 3
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: checkcast java/lang/String
      // 2fa: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2fd: pop
      // 2fe: goto 30e
      // 301: ldc2_w -6803153863694105544
      // 304: lload 3
      // 305: pop2
      // 306: pop2
      // 307: checkcast net/minecraft/class_151
      // 30a: invokestatic org/rusherhack/client/impl/C_B2AA74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30d: athrow
      // 30e: aload 6
      // 310: areturn
   }

   public C_B2AA74() {
      long var1 = b ^ 137331057754112L;
      short var10003 = 10852;
      long var10004 = 9222716688750001579L ^ var1;
      short var7 = 29420;
      long var10005 = 7176864372325606703L ^ var1;
      super("plugin", "Manage rusherhack plugins");
      int var3 = 1;
      String[] var10001 = new String[2];
      var3 = (boolean)1;
      var3 = 5 >> 3;
      boolean var10 = true;
      short var8 = 24481;
      var10005 = 4627645028011001967L ^ var1;
      var10005 = 6831117567390246065L;
      var10001[var3] = "plugins";
      var3 = 2 ^ 3;
      int var13 = 2 ^ 3;
      short var9 = 2998;
      var10005 = 2225127862826998897L ^ var1;
      var10005 = 6833758809390673489L;
      var10001[var3] = "5x";
      b<"Á">(this, var10001, 6830494202767614819L, var1);
   }

   @CommandExecutor
   private class_2561 T() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_B2AA74.b J
      // 003: ldc2_w 113455512120775
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 3678286610637953522
      // 00e: lload 1
      // 00f: invokedynamic Õ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w 3680217407040955412
      // 017: lload 1
      // 018: invokedynamic ÿ (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w 3678351616918176843
      // 020: lload 1
      // 021: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5BB6CC; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w 3679254797390024467
      // 029: lload 1
      // 02a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 9
      // 031: astore 3
      // 032: ldc2_w 3680217407040955412
      // 035: lload 1
      // 036: invokedynamic ÿ (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w 3678351616918176843
      // 03e: lload 1
      // 03f: invokedynamic Á (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5BB6CC; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w 3678101120148394611
      // 047: lload 1
      // 048: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: astore 10
      // 04f: ldc_w "x"
      // 052: ldc2_w 3677781685751810422
      // 055: lload 1
      // 056: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 3677724305288517033
      // 05e: lload 1
      // 05f: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: astore 6
      // 066: bipush 5
      // 067: bipush 2
      // 068: ishr
      // 069: dup
      // 06a: dup
      // 06b: pop2
      // 06c: istore 7
      // 06e: aload 10
      // 070: ldc2_w 3679880724126412689
      // 073: lload 1
      // 074: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifne 185
      // 07c: sipush 5428
      // 07f: ldc2_w 3699395492527533880
      // 082: lload 1
      // 083: lxor
      // 084: pop2
      // 085: pop
      // 086: ldc_w "Core Plugins (%d): \\n"
      // 089: ldc2_w 3679855029763179414
      // 08c: lload 1
      // 08d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: bipush 3
      // 093: bipush 5
      // 094: iand
      // 095: dup
      // 096: dup
      // 097: pop2
      // 098: anewarray 317
      // 09b: bipush 1
      // 09c: dup
      // 09d: pop2
      // 09e: dup
      // 09f: bipush 3
      // 0a0: bipush 2
      // 0a1: ishr
      // 0a2: bipush 1
      // 0a3: dup
      // 0a4: pop2
      // 0a5: aload 10
      // 0a7: ldc2_w 3679344890027143825
      // 0aa: lload 1
      // 0ab: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w 3678161425063502561
      // 0b3: lload 1
      // 0b4: invokedynamic Õ (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aastore
      // 0ba: ldc2_w 3680079607697850071
      // 0bd: lload 1
      // 0be: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w 3677724305288517033
      // 0c6: lload 1
      // 0c7: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w 3679421946104500906
      // 0cf: lload 1
      // 0d0: invokedynamic ÿ (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w 3679151889011647161
      // 0d8: lload 1
      // 0d9: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: astore 8
      // 0e0: aload 6
      // 0e2: aload 8
      // 0e4: ldc2_w 3678406516302281483
      // 0e7: lload 1
      // 0e8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 10
      // 0ef: ldc2_w 3677351574585103813
      // 0f2: lload 1
      // 0f3: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: astore 0
      // 0f9: pop
      // 0fa: aload 0
      // 0fb: ldc2_w 3679206040827360698
      // 0fe: lload 1
      // 0ff: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ifeq 185
      // 107: aload 0
      // 108: ldc2_w 3677606502724591997
      // 10b: lload 1
      // 10c: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: checkcast org/rusherhack/client/impl/C_86EDD6
      // 114: astore 5
      // 116: aload 3
      // 117: ifnull 181
      // 11a: iload 7
      // 11c: ifne 15a
      // 11f: goto 12c
      // 122: ldc2_w 3680035322376378044
      // 125: lload 1
      // 126: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 6
      // 12e: sipush 4259
      // 131: ldc2_w 8188382550492834465
      // 134: lload 1
      // 135: lxor
      // 136: pop2
      // 137: pop
      // 138: ldc ", "
      // 13a: ldc2_w 3677781685751810422
      // 13d: lload 1
      // 13e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w 3678183548340281379
      // 146: lload 1
      // 147: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: pop
      // 14d: goto 15a
      // 150: ldc2_w 3680035322376378044
      // 153: lload 1
      // 154: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 6
      // 15c: aload 4
      // 15e: aload 5
      // 160: bipush 3
      // 161: bipush 5
      // 162: iand
      // 163: dup
      // 164: dup
      // 165: pop2
      // 166: ldc2_w 3678534242844891202
      // 169: lload 1
      // 16a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w 3678406516302281483
      // 172: lload 1
      // 173: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: bipush 2
      // 179: bipush 5
      // 17a: iand
      // 17b: bipush 1
      // 17c: dup
      // 17d: pop2
      // 17e: istore 7
      // 180: pop
      // 181: aload 0
      // 182: goto 0fb
      // 185: new java/util/ArrayList
      // 188: dup
      // 189: invokespecial java/util/ArrayList.<init> ()V
      // 18c: astore 8
      // 18e: aload 9
      // 190: ldc2_w 3677351574585103813
      // 193: lload 1
      // 194: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: astore 0
      // 19a: aload 0
      // 19b: ldc2_w 3679206040827360698
      // 19e: lload 1
      // 19f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ifeq 1fa
      // 1a7: aload 0
      // 1a8: ldc2_w 3677606502724591997
      // 1ab: lload 1
      // 1ac: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: checkcast org/rusherhack/client/impl/C_86EDD6
      // 1b4: astore 5
      // 1b6: aload 10
      // 1b8: aload 5
      // 1ba: ldc2_w 3677664205129216101
      // 1bd: lload 1
      // 1be: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 3
      // 1c4: ifnull 1fc
      // 1c7: aload 3
      // 1c8: ifnull 1f5
      // 1cb: goto 1d8
      // 1ce: ldc2_w 3680035322376378044
      // 1d1: lload 1
      // 1d2: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: ifne 19a
      // 1db: goto 1e8
      // 1de: ldc2_w 3680035322376378044
      // 1e1: lload 1
      // 1e2: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: aload 8
      // 1ea: aload 5
      // 1ec: ldc2_w 3676236656246891086
      // 1ef: lload 1
      // 1f0: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: pop
      // 1f6: aload 3
      // 1f7: ifnonnull 19a
      // 1fa: iload 7
      // 1fc: ifne 224
      // 1ff: aload 6
      // 201: ldc_w "\u001e"
      // 204: ldc2_w 3679855029763179414
      // 207: lload 1
      // 208: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: ldc2_w 3678183548340281379
      // 210: lload 1
      // 211: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: pop
      // 217: goto 224
      // 21a: ldc2_w 3680035322376378044
      // 21d: lload 1
      // 21e: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 6
      // 226: sipush 24537
      // 229: ldc2_w 6767243503077369303
      // 22c: lload 1
      // 22d: lxor
      // 22e: pop2
      // 22f: pop
      // 230: ldc_w "Plugins (%d): \\n"
      // 233: ldc2_w 3677781685751810422
      // 236: lload 1
      // 237: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: bipush 3
      // 23d: bipush 5
      // 23e: iand
      // 23f: dup
      // 240: dup
      // 241: pop2
      // 242: anewarray 317
      // 245: bipush 1
      // 246: dup
      // 247: pop2
      // 248: dup
      // 249: bipush 2
      // 24a: bipush 5
      // 24b: iand
      // 24c: bipush 1
      // 24d: dup
      // 24e: pop2
      // 24f: aload 8
      // 251: ldc2_w 3677447249692749971
      // 254: lload 1
      // 255: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w 3678161425063502561
      // 25d: lload 1
      // 25e: invokedynamic Õ (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: aastore
      // 264: ldc2_w 3680079607697850071
      // 267: lload 1
      // 268: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ldc2_w 3677724305288517033
      // 270: lload 1
      // 271: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ldc2_w 3678935315985567151
      // 279: lload 1
      // 27a: invokedynamic ÿ (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ldc2_w 3679151889011647161
      // 282: lload 1
      // 283: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: ldc2_w 3678406516302281483
      // 28b: lload 1
      // 28c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: bipush 5
      // 292: bipush 2
      // 293: ishr
      // 294: dup
      // 295: dup
      // 296: pop2
      // 297: istore 7
      // 299: aload 8
      // 29b: ldc2_w 3678975528547054826
      // 29e: lload 1
      // 29f: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: astore 0
      // 2a5: pop
      // 2a6: aload 0
      // 2a7: ldc2_w 3679206040827360698
      // 2aa: lload 1
      // 2ab: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ifeq 332
      // 2b3: aload 0
      // 2b4: ldc2_w 3677606502724591997
      // 2b7: lload 1
      // 2b8: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: checkcast org/rusherhack/client/impl/C_86EDD6
      // 2c0: astore 5
      // 2c2: aload 3
      // 2c3: ifnull 32e
      // 2c6: iload 7
      // 2c8: ifne 307
      // 2cb: goto 2d8
      // 2ce: ldc2_w 3680035322376378044
      // 2d1: lload 1
      // 2d2: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: athrow
      // 2d8: aload 6
      // 2da: sipush 10250
      // 2dd: ldc2_w 3935064649309311488
      // 2e0: lload 1
      // 2e1: lxor
      // 2e2: pop2
      // 2e3: pop
      // 2e4: ldc_w "i4"
      // 2e7: ldc2_w 3679855029763179414
      // 2ea: lload 1
      // 2eb: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: ldc2_w 3678183548340281379
      // 2f3: lload 1
      // 2f4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: pop
      // 2fa: goto 307
      // 2fd: ldc2_w 3680035322376378044
      // 300: lload 1
      // 301: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: athrow
      // 307: aload 6
      // 309: aload 4
      // 30b: aload 5
      // 30d: bipush 5
      // 30e: bipush 2
      // 30f: ishr
      // 310: dup
      // 311: dup
      // 312: pop2
      // 313: ldc2_w 3678534242844891202
      // 316: lload 1
      // 317: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w 3678406516302281483
      // 31f: lload 1
      // 320: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_B2AA74.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: bipush 3
      // 326: bipush 2
      // 327: ishr
      // 328: bipush 1
      // 329: dup
      // 32a: pop2
      // 32b: istore 7
      // 32d: pop
      // 32e: aload 0
      // 32f: goto 2a7
      // 332: aload 6
      // 334: areturn
   }

   static {
      long var9 = b ^ 88576246032747L;
      d();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "\u001dS\u008a\u000b8ÍÈíÊüÌ1_U\u009da\u0010§Q/¬\u008b\u0017\u0082Ï¦¤\u001a\u008cJôó\u008d\u0010|©\u0005g¡yÞþªì\u001e\u009as½ßz \u008d\u0017Þ\u008eªâ\u0000\u0094ÒSªÒ\u001a`\u0002\u0083Yåw)\u0006&\u0003wBËÍ\u009e5à\u00ad³(3?hwÓ\u009e.\u0097À\u0015ÜÇ°òk-B.\u0011\u0088\u0094\u00174õþ\u0018È¸;¯£\u0087\u0092\u008eÆìÕ\u001bÏ\u0097\u0010G}|fæ©\u0007g)ù\b-[J\rú Ð~àu0\u0085\u009aZzX9\\\u0090I¬4ÕÔ\u0007ÇÆ¯9\u0091\u0081\u009a\u009b\u0082Wt¬±(ê8©Ý\u0086s\u0080\u008féÃæ£ö\\mÖ«ôkE¹@+8äVºMÇ\u008f\u0094ÐÖ\u0087v\u0097üØ\u001f\u0000\u0010\u001d\u0011¨ÎÏ\u008bÜ\\\u0090\u0013q\u000f_B\u0004L(\rÍs|\u0017-\u0083Æ!ÁÃ<\u009du%\u0012Ô¨ß\u0087«iJzý\u0090ç²Ýét\u009e\u000e\u0001hCvHº¤\u0010óx\u0085ëÝEþèøì¿Ýñ\u009f÷g";
      int var6 = "\u001dS\u008a\u000b8ÍÈíÊüÌ1_U\u009da\u0010§Q/¬\u008b\u0017\u0082Ï¦¤\u001a\u008cJôó\u008d\u0010|©\u0005g¡yÞþªì\u001e\u009as½ßz \u008d\u0017Þ\u008eªâ\u0000\u0094ÒSªÒ\u001a`\u0002\u0083Yåw)\u0006&\u0003wBËÍ\u009e5à\u00ad³(3?hwÓ\u009e.\u0097À\u0015ÜÇ°òk-B.\u0011\u0088\u0094\u00174õþ\u0018È¸;¯£\u0087\u0092\u008eÆìÕ\u001bÏ\u0097\u0010G}|fæ©\u0007g)ù\b-[J\rú Ð~àu0\u0085\u009aZzX9\\\u0090I¬4ÕÔ\u0007ÇÆ¯9\u0091\u0081\u009a\u009b\u0082Wt¬±(ê8©Ý\u0086s\u0080\u008féÃæ£ö\\mÖ«ôkE¹@+8äVºMÇ\u008f\u0094ÐÖ\u0087v\u0097üØ\u001f\u0000\u0010\u001d\u0011¨ÎÏ\u008bÜ\\\u0090\u0013q\u000f_B\u0004L(\rÍs|\u0017-\u0083Æ!ÁÃ<\u009du%\u0012Ô¨ß\u0087«iJzý\u0090ç²Ýét\u009e\u000e\u0001hCvHº¤\u0010óx\u0085ëÝEþèøì¿Ýñ\u009f÷g"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var26 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var26;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[13];
                     short var15 = 25375;
                     long var21 = 7610890988292758974L ^ var9;
                     long var22 = 8628139354896287546L;
                     String var16 = "4h4";
                     long var23 = 8621527295646732549L;
                     class_5250 var17 = class_2561.method_43470(var16);
                     long var24 = 8620629092383921728L;
                     long var29 = 8620679714948670997L;
                     У = var17.method_27692(class_124.field_1063);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var26;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "ó3\u001c¹¤æ\u0004\u008bkÛ\u0094&1¸rN8\u008c.Ä\u008d\u0097\tÜ\u00ad\u0085à\u000e@\u0085ð ¸o\u009f\f¼8Òt\u0004_¼\"úØòÎ§\u0005?:3<ó¶ÇT\u0013q-\u008eÍW\u0015\u0087ÚÑi\u0099P ½";
                  var6 = "ó3\u001c¹¤æ\u0004\u008bkÛ\u0094&1¸rN8\u008c.Ä\u008d\u0097\tÜ\u00ad\u0085à\u000e@\u0085ð ¸o\u009f\f¼8Òt\u0004_¼\"úØòÎ§\u0005?:3<ó¶ÇT\u0013q-\u008eÍW\u0015\u0087ÚÑi\u0099P ½"
                     .length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   @CommandExecutor
   @CommandExecutor$Argument({"plugin"})
   private class_2561 ò(String var1) {
      long var2 = b ^ 78607001265270L;
      C_B2AA74 var5 = this;
      String var10000 = b<"Õ">(8843599066726846531L, var2);
      Iterator var7 = b<"Á">(
         b<"Á">(b<"Á">(b<"ÿ">(8837155840335998373L, var2), 8844226477902269946L, var2), 8844637488439477922L, var2), 8843296808605195380L, var2
      );
      String var4 = var10000;

      while (b<"Á">(var7, 8844517951351569419L, var2)) {
         Object var8 = b<"Á">(var7, 8842918958308567244L, var2);

         C_86EDD6 var6;
         while (b<"Á">(b<"Á">(var6 = (C_86EDD6)var8, 8844060305007507437L, var2), var1, 8843833833039637607L, var2)) {
            int var10002 = 3 >> 2;
            boolean var10004 = true;
            var8 = b<"Á">(var5, var6, (boolean)var10002, 8844479464554172915L, var2);
            if (var4 != null) {
               return (class_2561)var8;
            }
         }
      }

      short var9 = 25648;
      long var10001 = 1553347140569945998L ^ var2;
      return b<"Õ">(b<"Õ">("Plugin not found.", 8843726773241823431L, var2), 8843036210983509016L, var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18699;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_B2AA74", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B2AA74" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 49;
               case 1 -> 40;
               case 2 -> 16;
               case 3 -> 47;
               case 4 -> 28;
               case 5 -> 51;
               case 6 -> 32;
               case 7 -> 53;
               case 8 -> 29;
               case 9 -> 60;
               case 10 -> 6;
               case 11 -> 25;
               case 12 -> 26;
               case 13 -> 15;
               case 14 -> 14;
               case 15 -> 62;
               case 16 -> 24;
               case 17 -> 23;
               case 18 -> 36;
               case 19 -> 37;
               case 20 -> 59;
               case 21 -> 18;
               case 22 -> 52;
               case 23 -> 7;
               case 24 -> 33;
               case 25 -> 43;
               case 26 -> 41;
               case 27 -> 17;
               case 28 -> 42;
               case 29 -> 4;
               case 30 -> 58;
               case 31 -> 38;
               case 32 -> 27;
               case 33 -> 22;
               case 34 -> 21;
               case 35 -> 0;
               case 36 -> 3;
               case 37 -> 54;
               case 38 -> 19;
               case 39 -> 31;
               case 40 -> 10;
               case 41 -> 61;
               case 42 -> 46;
               case 43 -> 9;
               case 44 -> 5;
               case 45 -> 20;
               case 46 -> 39;
               case 47 -> 56;
               case 48 -> 11;
               case 49 -> 48;
               case 50 -> 45;
               case 51 -> 63;
               case 52 -> 35;
               case 53 -> 44;
               case 54 -> 12;
               case 55 -> 13;
               case 56 -> 50;
               case 57 -> 8;
               case 58 -> 57;
               case 59 -> 1;
               case 60 -> 30;
               case 61 -> 55;
               case 62 -> 2;
               default -> 34;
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
      h[0] = "\u001arN$Uq\u0015g\u0016\u0010)V";
      h[1] = "\u0004RTT\u001f`\u000f]E\u001bbx\u001cZLR";
      h[2] = "<`LY,\"<`[\u0005 -&+[\u001b 8!Z\rEt{";
      h[3] = "Ig \\hUU}\"\u0000rAE~i\u0011vIC{3\\sMVyiÈ";
      h[4] = "\u0012<\u000fsRQ\u000e&\r/HE\u001e%F>LM\u0018 \u001csAT\u0014`\u001d)IH\u000e`!)EI(:\u00011S";
      h[5] = "I\u0019O\u0010>\nI\u0019XL2\u0005SRXR2\u0010T#\t\u000bkP";
      h[6] = "8\u0002\u001d\u000fx$8\u0002\nSt+\"I\nMt>%8[\u0014 u";
      h[7] = "$J7U%$/E&\u001aH /Y\u0012Qz=+E\"Q";
      h[8] = "\fpc?y\u000eyPh0hA\u0014Th,\\\n&Il0l\nl";
      h[9] = "\u0011\u0017;\u0004\u0007U\u000f\u001f!KjO\u0017\u001a(\u0006]I\u0014\u0018";
      h[10] = "\"[V;\u001cS)TGt}]\"_C.";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = "}&{Ba?}&l\u001em0gml\u0000m%`\u001c=Y:g";
      h[13] = "g6_V\u0019B{,]\n\u0003Vk/\u0016\u001b\u0007^m*LV\u0002Zx(\u0016Ș";
      h[14] = "p\u000f\u0011I\u0019[l\u0015\u0013\u0015\u0003O|\u0016X\u0004\u0007Gz\u0013\u0002I\u0002Co\u0011Xϯ";
      h[15] = "edbH-\u0018edu\u0014!\u0017\u007f/u\n!\u0002x^'Tt";
      h[16] = "\u007f\u0010\f}\u0000Xt\u001f\u001d2}@g\u0018\u0014{lA|\u001d\u001ey\\";
      h[17] = "1l\u0000?ui-v\u0002co}=uIrku;p\u0013?ј";
      h[18] = ";K<!Y\u0003Nk7.HL3s$)A\u0005[";
      h[19] = "Qkp)ZWMqru@C]r9dDK[wc)AONu9Ű";
      h[20] = "{I0';<{I'{73a\u0002'e7&fsu<g";
      h[21] = "Qs)nC4Mi+2Y ]j`#]([o:nP1W/;)\u001f\u0004Rd#%_5|`=%";
      h[22] = "5\u001f+C[q+\u00171\f<p:\f<V\u001av";
      h[23] = "9Gc1;+%]am!?5^*|&,3\u001bgp$37[`1\b<%Av~**\u0015Zir(02";
      h[24] = "w\u0016.z\u0000E\u00026%u\u0011\n\u007f.6r\u0018C\u0017";
      h[25] = void.class;
      i[25] = "java/lang/Void";
      h[26] = "\u0019\u0010>\u0016x4\u0007\u0018$Y\u00173\u0001\u00101;?2\u0007";
      h[27] = "\f S@#'\u0007/B\u000fD%\u0012$BD\u007f";
      h[28] = int.class;
      i[28] = "java/lang/Integer";
      h[29] = " \u0019/\u0019FKU9$\u0016W\u000447/\u001dS^@";
      h[30] = "TgqP:\bMocR\u0007[Yl\u001eUvTXz{\u0016jRP\u0000.R:@Pb\u007f\u0011cI5";
      h[31] = "\t9vR0mGd=00,U2z][o\u0004'bJ?6@<;0j4H9m\u000b$i\u0003[";
      h[32] = "\u0000K>~D\u001a\rI?$<ԭ1N$m[QW\r-{Sj";
      h[33] = "Q=&]\u0003[\u000f1=RqNY''B6^0!9EOU^& R\t0Q=&]\u0003[\u000f1=Rq";
      h[34] = "Wr~0PSP}~o.M\u0003q#gB\u007fT2}1\u0015(W1?dTL\u000eu$=.\u0011\u00110s~U\u0016\u001e0,\u0000";
      h[35] = "I}$\u0002Y]\u001c}i\u001e+ɩs#(\u001cOM\u0017zl\u0007\u00167";
      h[36] = "2\u001cL\u0012W0y\\IH7d\t\u001e\u0019\tS2mG]\u0012\nH0\u001bY\u0011M,i_BH7";
      h[37] = "9&WG90d&\u001e@K$hg\u000eC'\u0016<#_\u0019{A9w\n_;(odSJK}8\"\rV: 8k\n$";
      h[38] = "\n^\u0005@tBS\u001a\u001e\u0019\u000eKJ\u001f\u0010@ug\\\u0004\u001e^cmZ\u0019\u0014$7\u001aO\u0006\u0003@n^T_y\u00147\u001bA\u0007\u001bEtBHb";
      h[39] = "iJm!0Z0\u000evxJ\\7\u0017wEw\u0003jHk!4C`\u0015\u0011x7RhN/(7P2v(y6Z*\u0012q=-\u0003P";
      h[40] = "\u0000tVUW;\u0007{V\n)%Tw\u000b\u0002E\u0017\u00034UT\u0017@\u00056R\u0006[1X6\u001b\u0001)yF6[\u001bR~I6\u0004e";
      h[41] = "\u0010`Ue\u00062F7\u0007wv6\u0013y\u0019\u0015H!\u0018d\u001fp\u000b=\u001ele";
      h[42] = "a\u0003nnA<\"\nxfz18\u000f``\u001b<$i\"x\u001c7%\fad\u001a?_Y%4\b?=\bfm\u0001Z";
      h[43] = "F\\tKo\u0000\u001cG$\u0018\u0013\u0015\u001bA)\u0016\u007f'J\u0006uN+pO\u00015\u0015i\u0014\u0016E.L\u0013I\t\u0000y\u000fhN\u0006\u0000&q";
      h[44] = "'tRUsi*vS\u000f\u000bƲ\u0016qHFl\"p2APd\u0019";
      h[45] = "v\u007fcj3^\u007f({iJş\u001f*9l.O{s}ww5";
      h[46] = "l}M,$~/t[$\u001fy.zE\"c\u007f(\u0017Q\"/h\"u\u0007u}zR";
      h[47] = "YyR\u00033=@q@\u0001\u000e|YlP8ldR XVk}Ef=";
      h[48] = "m\"o \fJ;u=2|Hj0\u0019=\fT\u0003{fm\u000eMa*%4\u0007(";
      h[49] = "=\u0017\u0010rM-0\u0015\u0011(5č\f\u0012\naRfjQ\u0003wZ]";
      h[50] = "B3G;Ig\u0001:Q3rz\u001d+X\\\u0010b\u0016gP2\u0017{\u0001!5";
      h[51] = "\u0016#Hv:\u0002\u0002\"Ul\u0002\u0016\u001e4@zUAGf\u0014\u0016k\u0002\u00139\u001cl\u007f\u0003\u000e#";
      h[52] = "2 bTS`&!\u007fNkt:7jX<#ce34\u0002`7:6N\u0016a* ";
      h[53] = "\u0000E:'=P\u0019M(%\u0000\u000b\u001dO/u|\r\u001b\";u0\u001a\u0011@m\"b\ba";
      h[54] = "q\n\u001f\u0016p\u001ee\u000b\u0002\fH\ny\u001d\u0017\u001a\u001f] NHv!\u001et\u0010K\f5\u001fi\n";
      h[55] = "\u001bF\tbwk\u001cI\t=\tuOET5eG\u0018\u0006\nc3\u0010KCX21j_BE(\t)]\u0004\u0004,r.R\u0004[R";
      h[56] = "\u0000 :y\u0016N\u0014!'c.Z\b72uy\rQdo\u0019GN\u0005:ncSO\u0018 ";
      h[57] = "Y>\u0004\u0007\u0004YPi\u001c\u0004}Ň0k^\u0001\u0019HT2\u001a\u001a@2";
      h[58] = "w\u0007 \t&mc]{\u001cMqz=`\u0019,krf%_1ig\u0002|\u001b*0\u001d";
      h[59] = "K''l?\u0016\u0014{\"8G\u001aHv\f5&\u001a_w>Q'LB&;#!\u001fJ%E1:I_b: ?\u001dT\u001a";
      h[60] = "fD\u0006g\u0003:l\u0010\tg:ҍ\r\u0018\u0003-[|}\u0015\u0001,\u0001\u0004";
      h[61] = "L\u0010]\u001d\b\u0005K\u001f]Bv\u001b\u0018\u0013\u0000J\u001a)LWP\u0010L~E\u000e]\u0017\n\u000e\u001f\u0015\rDvG\nRPS\r@\u0005R\u000f-";
      h[62] = "la\b\u0005rnx;S\u0010\u0019g~xY\tu\u000e?<H\u000bcjfxSR\u0019dg<^\u0004yp=gKo";
      h[63] = "\u001dZ_OzBAD\u0015\bCȷqVA\u00149G\u001a_\u0016\f:>A\u0006\u0010\u0000&\\\u0010EI\tC\u000e\u0010\u0002\u0017\u000e3T\u000bRDr";
      h[64] = "\\\"\tl6rUu\u0011oOƈ5.PpsgG(\u0003xp\u0019";
      h[65] = "B\u0004W\u001e%eKSO\u001d\\ĥ+Q\r\u00188tO\bI\u0003a\u000e";
      h[66] = "t\u001e/^C\u001d`\u001f2D{\t|\t'R,^%Z{>\u0012\u001dq\u0004{D\u0006\u001cl\u001e";
      h[67] = "@p5\n\u0006\u0014I'-\t\u007fҺ)%o\f\u001b\u0005M|+\u0017B\u007f";
      h[68] = "8td\\\u001akdj.\u001b#~T|{\\Zh*ms\u0010\u001c\u00179|+\u0018\\i(tg^#";
      h[69] = "m\u0005\u00040qP4A\u001fi\u000bZ3C\u001d=w4m\u0005\u00040qP4A\u001fi\u000bW;\u0007\u0004/a^7@\nT2\b(]\u00020kL3\u0004x";
      h[70] = "\u001bh--\u001cMFhd*nRF8p\"9\u0006\u001bn*vn\u0000\u001alw<\u001f]\u001a%p";
      h[71] = "\u001c:\u0016hOQ\u0016n\u0019hvΧw<ElLVI6\u0011cL";
      h[72] = "\u0010l6(E>I(-q?;R\u001a.%Y9)`sqM?K10(DZ";
      h[73] = "3L\u0007L\u0003\u00047W\u001bM3K^\u0010VNW\u001d:I\u0012U\u000egg\u0015\u0016VI\u0003>Q\r\u000f3";
      h[74] = "\u0004T-S02G];[\u000b5As:Lw%:\u000ef\ty1X_%PpT";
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
               var12 = n(707111998547674L, 0L);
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
               var23 = n(707111998547674L, 0L);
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
               var23 = n(707111998547674L, 0L);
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
         if (var8 != 234 && var8 != 'P' && var8 != 255 && var8 != 'Y') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B2AA74" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
