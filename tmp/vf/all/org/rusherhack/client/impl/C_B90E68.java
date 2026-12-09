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
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class C_B90E68 extends Command {
   private final class_2561[] ϝ;
   private static final long b = C_D10D50.a(2738829442306028367L, -4424690621075609198L, MethodHandles.lookup().lookupClass()).a(90363468714462L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[35];
   private static final String[] l = new String[35];

   public C_B90E68() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_B90E68.b J
      // 003: ldc2_w 93778780052992
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -6399738064104547069
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 011: sipush 11238
      // 014: ldc2_w 1111451488455181215
      // 017: lload 1
      // 018: lxor
      // 019: invokedynamic f (IJ)I bsm=org/rusherhack/client/impl/C_B90E68.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: aload 0
      // 01f: dup_x1
      // 020: sipush 1567
      // 023: ldc2_w 2497454989199639580
      // 026: lload 1
      // 027: lxor
      // 028: pop2
      // 029: pop
      // 02a: ldc "credits"
      // 02c: sipush 25347
      // 02f: ldc2_w 1274133527121912067
      // 032: lload 1
      // 033: lxor
      // 034: pop2
      // 035: pop
      // 036: ldc "Get a list of contributors and their contributions"
      // 038: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 03b: invokespecial org/rusherhack/client/api/feature/command/Command.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 03e: bipush 1
      // 03f: dup
      // 040: pop2
      // 041: anewarray 67
      // 044: bipush 1
      // 045: dup
      // 046: pop2
      // 047: dup
      // 048: bipush 2
      // 049: bipush 5
      // 04a: iand
      // 04b: bipush 1
      // 04c: dup
      // 04d: pop2
      // 04e: sipush 16615
      // 051: ldc2_w 7183781879556981493
      // 054: lload 1
      // 055: lxor
      // 056: pop2
      // 057: pop
      // 058: ldc "John200410 - Founder / CEO / Developer"
      // 05a: ldc2_w -6400553812520938635
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast java/lang/String
      // 063: ldc2_w -6400213239187053118
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: checkcast java/lang/String
      // 06c: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 06f: ldc2_w -6403295877501155906
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 078: sipush 5344
      // 07b: ldc2_w 1560671920690887836
      // 07e: lload 1
      // 07f: lxor
      // 080: invokedynamic f (IJ)I bsm=org/rusherhack/client/impl/C_B90E68.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w -6399783200363575419
      // 088: lload 1
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 08e: new net/minecraft/class_2558$class_10608
      // 091: dup
      // 092: sipush 1895
      // 095: ldc2_w 9125232220406252913
      // 098: lload 1
      // 099: lxor
      // 09a: pop2
      // 09b: pop
      // 09c: ldc "<enc:1b438ec>"
      // 09e: ldc2_w -6400309783200505101
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast java/lang/String
      // 0a7: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 0aa: ldc2_w -6399869959035788615
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast java/lang/String
      // 0b3: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 0b6: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 0b9: ldc2_w -6400689434747665986
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_2558
      // 0c2: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 0c5: ldc2_w -6400380352981062356
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_2583
      // 0ce: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 0d1: aastore
      // 0d2: dup
      // 0d3: bipush 3
      // 0d4: bipush 5
      // 0d5: iand
      // 0d6: dup
      // 0d7: dup
      // 0d8: pop2
      // 0d9: sipush 825
      // 0dc: ldc2_w 5808121272284676394
      // 0df: lload 1
      // 0e0: lxor
      // 0e1: pop2
      // 0e2: pop
      // 0e3: ldc "historian - Contributor"
      // 0e5: ldc2_w -6400553812520938635
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast java/lang/String
      // 0ee: ldc2_w -6400213239187053118
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast java/lang/String
      // 0f7: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0fa: ldc2_w -6403295877501155906
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 103: new net/minecraft/class_2558$class_10608
      // 106: dup
      // 107: sipush 28547
      // 10a: ldc2_w 7756625352450272651
      // 10d: lload 1
      // 10e: lxor
      // 10f: pop2
      // 110: pop
      // 111: ldc "<enc:60386e94>"
      // 113: ldc2_w -6400309783200505101
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: checkcast java/lang/String
      // 11c: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 11f: ldc2_w -6399869959035788615
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: checkcast java/lang/String
      // 128: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 12b: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 12e: ldc2_w -6400689434747665986
      // 131: lload 1
      // 132: pop2
      // 133: pop2
      // 134: checkcast net/minecraft/class_2558
      // 137: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 13a: ldc2_w -6400380352981062356
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_2583
      // 143: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 146: aastore
      // 147: dup
      // 148: bipush 2
      // 149: bipush 1
      // 14a: dup
      // 14b: pop2
      // 14c: sipush 8533
      // 14f: ldc2_w 7889810371350209358
      // 152: lload 1
      // 153: lxor
      // 154: pop2
      // 155: pop
      // 156: ldc "charlie353535 - Background Particles"
      // 158: ldc2_w -6400553812520938635
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast java/lang/String
      // 161: ldc2_w -6400213239187053118
      // 164: lload 1
      // 165: pop2
      // 166: pop2
      // 167: checkcast java/lang/String
      // 16a: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 16d: ldc2_w -6403295877501155906
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 176: new net/minecraft/class_2558$class_10608
      // 179: dup
      // 17a: sipush 32478
      // 17d: ldc2_w 9040783662622014660
      // 180: lload 1
      // 181: lxor
      // 182: pop2
      // 183: pop
      // 184: ldc "/#3'4mhx >3?25i4(:h4/65;.2tbtbtb"
      // 186: ldc2_w -6400309783200505101
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast java/lang/String
      // 18f: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 192: ldc2_w -6399869959035788615
      // 195: lload 1
      // 196: pop2
      // 197: pop2
      // 198: checkcast java/lang/String
      // 19b: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 19e: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 1a1: ldc2_w -6400689434747665986
      // 1a4: lload 1
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast net/minecraft/class_2558
      // 1aa: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 1ad: ldc2_w -6400380352981062356
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast net/minecraft/class_2583
      // 1b6: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 1b9: aastore
      // 1ba: dup
      // 1bb: bipush 3
      // 1bc: bipush 1
      // 1bd: dup
      // 1be: pop2
      // 1bf: sipush 7102
      // 1c2: ldc2_w 2863959580376340915
      // 1c5: lload 1
      // 1c6: lxor
      // 1c7: pop2
      // 1c8: pop
      // 1c9: ldc "jagrosh - DiscordIPC"
      // 1cb: ldc2_w -6400553812520938635
      // 1ce: lload 1
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: checkcast java/lang/String
      // 1d4: ldc2_w -6400213239187053118
      // 1d7: lload 1
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast java/lang/String
      // 1dd: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1e0: ldc2_w -6403295877501155906
      // 1e3: lload 1
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 1e9: new net/minecraft/class_2558$class_10608
      // 1ec: dup
      // 1ed: sipush 17142
      // 1f0: ldc2_w 6855528323136602364
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: pop2
      // 1f6: pop
      // 1f7: ldc "<enc:2f930be7>"
      // 1f9: ldc2_w -6400309783200505101
      // 1fc: lload 1
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: checkcast java/lang/String
      // 202: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 205: ldc2_w -6399869959035788615
      // 208: lload 1
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast java/lang/String
      // 20e: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 211: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 214: ldc2_w -6400689434747665986
      // 217: lload 1
      // 218: pop2
      // 219: pop2
      // 21a: checkcast net/minecraft/class_2558
      // 21d: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 220: ldc2_w -6400380352981062356
      // 223: lload 1
      // 224: pop2
      // 225: pop2
      // 226: checkcast net/minecraft/class_2583
      // 229: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 22c: aastore
      // 22d: dup
      // 22e: bipush 4
      // 22f: bipush 1
      // 230: dup
      // 231: pop2
      // 232: sipush 23071
      // 235: ldc2_w 1719498309465561113
      // 238: lload 1
      // 239: lxor
      // 23a: pop2
      // 23b: pop
      // 23c: ldc "Experience.Monks - Gaussian Blur GLSL shader"
      // 23e: ldc2_w -6400553812520938635
      // 241: lload 1
      // 242: pop2
      // 243: pop2
      // 244: checkcast java/lang/String
      // 247: ldc2_w -6400213239187053118
      // 24a: lload 1
      // 24b: pop2
      // 24c: pop2
      // 24d: checkcast java/lang/String
      // 250: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 253: ldc2_w -6403295877501155906
      // 256: lload 1
      // 257: pop2
      // 258: pop2
      // 259: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 25c: new net/minecraft/class_2558$class_10608
      // 25f: dup
      // 260: sipush 18928
      // 263: ldc2_w 2629188601286642664
      // 266: lload 1
      // 267: lxor
      // 268: pop2
      // 269: pop
      // 26a: ldc "<enc:4f241437>"
      // 26c: ldc2_w -6400309783200505101
      // 26f: lload 1
      // 270: pop2
      // 271: pop2
      // 272: checkcast java/lang/String
      // 275: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 278: ldc2_w -6399869959035788615
      // 27b: lload 1
      // 27c: pop2
      // 27d: pop2
      // 27e: checkcast java/lang/String
      // 281: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 284: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 287: ldc2_w -6400689434747665986
      // 28a: lload 1
      // 28b: pop2
      // 28c: pop2
      // 28d: checkcast net/minecraft/class_2558
      // 290: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 293: ldc2_w -6400380352981062356
      // 296: lload 1
      // 297: pop2
      // 298: pop2
      // 299: checkcast net/minecraft/class_2583
      // 29c: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 29f: aastore
      // 2a0: dup
      // 2a1: bipush 5
      // 2a2: bipush 1
      // 2a3: dup
      // 2a4: pop2
      // 2a5: sipush 8751
      // 2a8: ldc2_w 2807798657281892387
      // 2ab: lload 1
      // 2ac: lxor
      // 2ad: pop2
      // 2ae: pop
      // 2af: ldc "Shadow_Fiend - 3d Line shader"
      // 2b1: ldc2_w -6400553812520938635
      // 2b4: lload 1
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: checkcast java/lang/String
      // 2ba: ldc2_w -6400213239187053118
      // 2bd: lload 1
      // 2be: pop2
      // 2bf: pop2
      // 2c0: checkcast java/lang/String
      // 2c3: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2c6: ldc2_w -6403295877501155906
      // 2c9: lload 1
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 2cf: new net/minecraft/class_2558$class_10608
      // 2d2: dup
      // 2d3: sipush 30227
      // 2d6: ldc2_w 6472738641767068696
      // 2d9: lload 1
      // 2da: lxor
      // 2db: pop2
      // 2dc: pop
      // 2dd: ldc "?3#7$}xh0.#/\"%y$8*x/f3:s96&"
      // 2df: ldc2_w -6400309783200505101
      // 2e2: lload 1
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: checkcast java/lang/String
      // 2e8: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 2eb: ldc2_w -6399869959035788615
      // 2ee: lload 1
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: checkcast java/lang/String
      // 2f4: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 2f7: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 2fa: ldc2_w -6400689434747665986
      // 2fd: lload 1
      // 2fe: pop2
      // 2ff: pop2
      // 300: checkcast net/minecraft/class_2558
      // 303: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 306: ldc2_w -6400380352981062356
      // 309: lload 1
      // 30a: pop2
      // 30b: pop2
      // 30c: checkcast net/minecraft/class_2583
      // 30f: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 312: aastore
      // 313: dup
      // 314: sipush 3286
      // 317: ldc2_w 9003025218703942827
      // 31a: lload 1
      // 31b: lxor
      // 31c: invokedynamic f (IJ)I bsm=org/rusherhack/client/impl/C_B90E68.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: bipush 1
      // 322: dup
      // 323: pop2
      // 324: sipush 32059
      // 327: ldc2_w 3312999680707165991
      // 32a: lload 1
      // 32b: lxor
      // 32c: pop2
      // 32d: pop
      // 32e: ldc "etianl - Discovery of NewChunks Palette mode"
      // 330: ldc2_w -6400553812520938635
      // 333: lload 1
      // 334: pop2
      // 335: pop2
      // 336: checkcast java/lang/String
      // 339: ldc2_w -6400213239187053118
      // 33c: lload 1
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast java/lang/String
      // 342: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 345: ldc2_w -6403295877501155906
      // 348: lload 1
      // 349: pop2
      // 34a: pop2
      // 34b: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 34e: new net/minecraft/class_2558$class_10608
      // 351: dup
      // 352: sipush 26142
      // 355: ldc2_w 5741369326406657027
      // 358: lload 1
      // 359: lxor
      // 35a: pop2
      // 35b: pop
      // 35c: ldc "?3#7$}xh0.#/\"%y$8*x\"#.6);"
      // 35e: ldc2_w -6400309783200505101
      // 361: lload 1
      // 362: pop2
      // 363: pop2
      // 364: checkcast java/lang/String
      // 367: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 36a: ldc2_w -6399869959035788615
      // 36d: lload 1
      // 36e: pop2
      // 36f: pop2
      // 370: checkcast java/lang/String
      // 373: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 376: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 379: ldc2_w -6400689434747665986
      // 37c: lload 1
      // 37d: pop2
      // 37e: pop2
      // 37f: checkcast net/minecraft/class_2558
      // 382: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 385: ldc2_w -6400380352981062356
      // 388: lload 1
      // 389: pop2
      // 38a: pop2
      // 38b: checkcast net/minecraft/class_2583
      // 38e: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 391: aastore
      // 392: dup
      // 393: sipush 28384
      // 396: ldc2_w 2096494489349359262
      // 399: lload 1
      // 39a: lxor
      // 39b: invokedynamic f (IJ)I bsm=org/rusherhack/client/impl/C_B90E68.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: bipush 1
      // 3a1: dup
      // 3a2: pop2
      // 3a3: sipush 26925
      // 3a6: ldc2_w 5313485246014319407
      // 3a9: lload 1
      // 3aa: lxor
      // 3ab: pop2
      // 3ac: pop
      // 3ad: ldc "rfresh - Help with NewChunks Palette mode"
      // 3af: ldc2_w -6400553812520938635
      // 3b2: lload 1
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: checkcast java/lang/String
      // 3b8: ldc2_w -6400213239187053118
      // 3bb: lload 1
      // 3bc: pop2
      // 3bd: pop2
      // 3be: checkcast java/lang/String
      // 3c1: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 3c4: ldc2_w -6403295877501155906
      // 3c7: lload 1
      // 3c8: pop2
      // 3c9: pop2
      // 3ca: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 3cd: new net/minecraft/class_2558$class_10608
      // 3d0: dup
      // 3d1: sipush 1402
      // 3d4: ldc2_w 3772103221817673572
      // 3d7: lload 1
      // 3d8: lxor
      // 3d9: pop2
      // 3da: pop
      // 3db: ldc "?3#7$}xh0.#/\"%y$8*x51524?ux"
      // 3dd: ldc2_w -6400309783200505101
      // 3e0: lload 1
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: checkcast java/lang/String
      // 3e6: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 3e9: ldc2_w -6399869959035788615
      // 3ec: lload 1
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: checkcast java/lang/String
      // 3f2: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 3f5: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 3f8: ldc2_w -6400689434747665986
      // 3fb: lload 1
      // 3fc: pop2
      // 3fd: pop2
      // 3fe: checkcast net/minecraft/class_2558
      // 401: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 404: ldc2_w -6400380352981062356
      // 407: lload 1
      // 408: pop2
      // 409: pop2
      // 40a: checkcast net/minecraft/class_2583
      // 40d: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 410: aastore
      // 411: dup
      // 412: sipush 7206
      // 415: ldc2_w 7005496373802595422
      // 418: lload 1
      // 419: lxor
      // 41a: invokedynamic f (IJ)I bsm=org/rusherhack/client/impl/C_B90E68.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: bipush 1
      // 420: dup
      // 421: pop2
      // 422: sipush 19731
      // 425: ldc2_w 1804141967188446980
      // 428: lload 1
      // 429: lxor
      // 42a: pop2
      // 42b: pop
      // 42c: ldc "weisJ - JSVG SVG rasterizer"
      // 42e: ldc2_w -6400553812520938635
      // 431: lload 1
      // 432: pop2
      // 433: pop2
      // 434: checkcast java/lang/String
      // 437: ldc2_w -6400213239187053118
      // 43a: lload 1
      // 43b: pop2
      // 43c: pop2
      // 43d: checkcast java/lang/String
      // 440: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 443: ldc2_w -6403295877501155906
      // 446: lload 1
      // 447: pop2
      // 448: pop2
      // 449: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 44c: new net/minecraft/class_2558$class_10608
      // 44f: dup
      // 450: sipush 13242
      // 453: ldc2_w 488106079506706859
      // 456: lload 1
      // 457: lxor
      // 458: pop2
      // 459: pop
      // 45a: ldc "<enc:7be55279>"
      // 45c: ldc2_w -6400309783200505101
      // 45f: lload 1
      // 460: pop2
      // 461: pop2
      // 462: checkcast java/lang/String
      // 465: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 468: ldc2_w -6399869959035788615
      // 46b: lload 1
      // 46c: pop2
      // 46d: pop2
      // 46e: checkcast java/lang/String
      // 471: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 474: invokespecial net/minecraft/class_2558$class_10608.<init> (Ljava/net/URI;)V
      // 477: ldc2_w -6400689434747665986
      // 47a: lload 1
      // 47b: pop2
      // 47c: pop2
      // 47d: checkcast net/minecraft/class_2558
      // 480: invokevirtual net/minecraft/class_2583.method_10958 (Lnet/minecraft/class_2558;)Lnet/minecraft/class_2583;
      // 483: ldc2_w -6400380352981062356
      // 486: lload 1
      // 487: pop2
      // 488: pop2
      // 489: checkcast net/minecraft/class_2583
      // 48c: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 48f: aastore
      // 490: putfield org/rusherhack/client/impl/C_B90E68.ϝ [Lnet/minecraft/class_2561;
      // 493: aload 0
      // 494: sipush 4718
      // 497: ldc2_w 3796493304069159441
      // 49a: lload 1
      // 49b: lxor
      // 49c: invokedynamic f (IJ)I bsm=org/rusherhack/client/impl/C_B90E68.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: bipush 1
      // 4a2: dup
      // 4a3: pop2
      // 4a4: anewarray 75
      // 4a7: bipush 1
      // 4a8: dup
      // 4a9: pop2
      // 4aa: dup
      // 4ab: bipush 3
      // 4ac: bipush 2
      // 4ad: ishr
      // 4ae: bipush 1
      // 4af: dup
      // 4b0: pop2
      // 4b1: sipush 17980
      // 4b4: ldc2_w 2668110102738650165
      // 4b7: lload 1
      // 4b8: lxor
      // 4b9: pop2
      // 4ba: pop
      // 4bb: ldc "contributors"
      // 4bd: ldc2_w -6400553812520938635
      // 4c0: lload 1
      // 4c1: pop2
      // 4c2: pop2
      // 4c3: checkcast java/lang/String
      // 4c6: aastore
      // 4c7: dup
      // 4c8: bipush 2
      // 4c9: bipush 3
      // 4ca: ixor
      // 4cb: dup
      // 4cc: dup
      // 4cd: pop2
      // 4ce: sipush 12663
      // 4d1: ldc2_w 6155900062646907752
      // 4d4: lload 1
      // 4d5: lxor
      // 4d6: pop2
      // 4d7: pop
      // 4d8: ldc "4(93%.52#.8)$"
      // 4da: ldc2_w -6400309783200505101
      // 4dd: lload 1
      // 4de: pop2
      // 4df: pop2
      // 4e0: checkcast java/lang/String
      // 4e3: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 4e6: aastore
      // 4e7: dup
      // 4e8: bipush 2
      // 4e9: bipush 1
      // 4ea: dup
      // 4eb: pop2
      // 4ec: sipush 32250
      // 4ef: ldc2_w 3513793612557385727
      // 4f2: lload 1
      // 4f3: lxor
      // 4f4: pop2
      // 4f5: pop
      // 4f6: ldc "author"
      // 4f8: ldc2_w -6400553812520938635
      // 4fb: lload 1
      // 4fc: pop2
      // 4fd: pop2
      // 4fe: checkcast java/lang/String
      // 501: aastore
      // 502: dup
      // 503: bipush 3
      // 504: bipush 1
      // 505: dup
      // 506: pop2
      // 507: sipush 24318
      // 50a: ldc2_w 1839402256072596720
      // 50d: lload 1
      // 50e: lxor
      // 50f: pop2
      // 510: pop
      // 511: ldc "62#/85$"
      // 513: ldc2_w -6400309783200505101
      // 516: lload 1
      // 517: pop2
      // 518: pop2
      // 519: checkcast java/lang/String
      // 51c: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 51f: aastore
      // 520: dup
      // 521: bipush 4
      // 522: bipush 1
      // 523: dup
      // 524: pop2
      // 525: sipush 19711
      // 528: ldc2_w 6250390375691243256
      // 52b: lload 1
      // 52c: lxor
      // 52d: pop2
      // 52e: pop
      // 52f: ldc "credit"
      // 531: ldc2_w -6400553812520938635
      // 534: lload 1
      // 535: pop2
      // 536: pop2
      // 537: checkcast java/lang/String
      // 53a: aastore
      // 53b: dup
      // 53c: bipush 5
      // 53d: bipush 1
      // 53e: dup
      // 53f: pop2
      // 540: sipush 30935
      // 543: ldc2_w 1685791597591132883
      // 546: lload 1
      // 547: lxor
      // 548: pop2
      // 549: pop
      // 54a: ldc "$%\"3"
      // 54c: ldc2_w -6400309783200505101
      // 54f: lload 1
      // 550: pop2
      // 551: pop2
      // 552: checkcast java/lang/String
      // 555: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 558: aastore
      // 559: ldc2_w -6400633983522996525
      // 55c: lload 1
      // 55d: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_B90E68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: astore 3
      // 563: aload 3
      // 564: ifnonnull 59e
      // 567: ldc2_w -6400004297416716808
      // 56a: lload 1
      // 56b: pop2
      // 56c: pop2
      // 56d: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 570: ifeq 594
      // 573: goto 583
      // 576: ldc2_w -6403419011052841724
      // 579: lload 1
      // 57a: pop2
      // 57b: pop2
      // 57c: checkcast net/minecraft/class_151
      // 57f: invokestatic org/rusherhack/client/impl/C_B90E68.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 582: athrow
      // 583: bipush 0
      // 584: goto 595
      // 587: ldc2_w -6403419011052841724
      // 58a: lload 1
      // 58b: pop2
      // 58c: pop2
      // 58d: checkcast net/minecraft/class_151
      // 590: invokestatic org/rusherhack/client/impl/C_B90E68.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 593: athrow
      // 594: bipush 1
      // 595: ldc2_w -6403487515430684128
      // 598: lload 1
      // 599: pop2
      // 59a: pop2
      // 59b: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 59e: return
   }

   @CommandExecutor
   public class_2561 Ġ() {
      long var1 = b ^ 105121760787052L;
      long var10000 = 4846887989536258415L;
      String var11 = C_BA455E.ɖ();
      short var10001 = 10360;
      long var10002 = 9206054464718458389L ^ var1;
      var10002 = 4846050121990813465L;
      String var14 = "Credits: ";
      var10002 = 4846389037447643566L;
      class_5250 var10 = class_2561.method_43470(var14);
      String var3 = var11;
      long var15 = 4846094700716327085L;
      class_2561[] var7 = this.ϝ;
      int var6 = this.ϝ.length;
      int var12 = 5 >> 3;
      boolean var21 = true;
      int var5 = var12;

      while (true) {
         if (var12 >= var6) {
            var13 = var10;
            short var25 = 28423;
            long var27 = 1249511058598103419L ^ var1;
            var27 = 4846050121990813465L;
            String var26 = "\\n\\n";
            var27 = 4846961132209302709L;
            var10.method_27693(var26);
            break;
         }

         class_2561 var8 = var7[var5];

         try {
            var10001 = 1711;
            var10002 = 2930631625323897036L ^ var1;
            var10002 = 4846298678174582431L;
            String var18 = C_7B66BF.Ӿ("]gw");
            var10002 = 4846961132209302709L;
            var13 = var10.method_27693(var18);
            var5++;
            long var10003 = 4846184473248361599L;
            var10.method_10852(var8);
            if (var3 == null) {
               break;
            }

            var12 = var5;
         } catch (class_151 var9) {
            long var16 = 4849944171216941416L;
            throw a(var9);
         }
      }

      short var30 = 12495;
      long var10004 = 3592568839980701370L ^ var1;
      var10004 = 4846298678174582431L;
      String var31 = C_7B66BF.Ӿ("<enc:27c243a3>");
      var10004 = 4846961132209302709L;
      var10.method_27693(var31);
      return var13;
   }

   static {
      d();
      long var11 = b ^ 47281128428283L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[30];
      int var18 = 0;
      String var17 = "\u008d^T\u0004>Ý¾_ÉÙÈrEø\u0005fö\bê£\u0012Èe\u0097©ÁEµHÁ\u0004\u009e²7'H4\u001d?ìæô\u0007}vS\u0082b\u001c\u008f«\u009d È\u0088£ì$@mN\u0096@þ\u001bjj\u0083è;\u0015\u00980\u0094Û¬\bHe_\\ª9\u008c[;ÕZÔòP\u0085\u008cs8|¸£Ð~[®\u0091î\u0089G\u0007v´H\u001c&I&JÌ\u000fMU8o@Á¯r\u001f]Az\t6Å\r\n\u008bà\u0011Kjû!pFÝ2ªâ\"#\u0000þ\u009e\u0000nº@\u0092#i\u0012Gz\u0001(öÁyj\u00048\u0093ûB\u009eõ\u009f\u0084ÛNÑ!ý¨J>Ô +ü\u0001ß\b\u0084²\u009d\u009dô\b\u0011\u00922Øé³\u0093MØñº\u0096B=F\u0093¡ÖÐ\u000fð\u00102Ç\u008e\u0013õ£twq¶\u008aå¾á\u009e[\u0010Úw\u000e«\u001b\u0080X\u0014i\u0018c¶/»?80z-\bNG[]Ös2%3íÀ\u0012Ö\u0006Wwõâ ÁT\fY\u0089ÛØÜÓÔ¦hSlzL$\u00adM±Cc³qáj(\u009b-SD<lÎ×S\u0005ó Öúbh\u0081lÛ\u009fË£\u001cáa\u0000a8nÁmnD*×\u0080\u0087ß\u0099\u0092P<\u0099Á\u0017\u008a¤:ã\u009aà¤U\u0012O\u001e\u00065\nG x·£3ÿ~\u009e\u0086Ï¥O=ù©6,«æîµÙxãetó\u0003ßÀ¸\u008eÅs\u008b\u0091=§ý\u009e\u009fQfÍÈÈ\u0093;±\u008a+\u0000Ä\u0005AëÚò¡zG XÝ\u00ad\u0002x\u0005±\u0095\báÌ2pÑ1\u009cP[}þûHFªS\u0096)\u008cíÚÓ\u0012PÇ¨%\u00931(\u007f k\f\u009fª7?\u0016ô÷þ!ôêA\u009f,P±\u0085ëLç9\u009bÙ\u001d×\u0081DyÞ¼½\u0080ø\u0083ø½´î÷\u0082â\u008f²X[4\u0004¸y\u0089ä²\u0092Jº¥$eMó\u001a\u0086\u009dS)\u0097C\u0000³\u0007 \u0083\u0016\u0098Í\u009f\u009b+R:\\i¶¹\u0087\u001f/%\u0016ö#Õ__\u009e\u0084*»].á?{P:ÀI¸@µã\u008cB¶ò®\n#Ô&2Ë\u0001 ×¶^¤µ\u0087Öæ ß|\u007f×=\u0096ttEtÑß\u008b\u001f\u0015\u0097Ï>_\u009aª\u0088z\u0080õÿÑ\u009c+@±ù\u0010\\im\u0092~@âZÑi§05\u0087[\u0099\u008dÚ\u0010\u0085ú\u0002Ò®Ô@\u0098êÐû3mõ\u0087 \u0010Õ&Ì|\u0015Æ\u008e\r\u0082µÍ\u001d_\u0000\u0006Q\u0010ûLT`11\u008a\u0014gÆe\u0093\u001a\u0080û\u0019H|\u00004¼i¹È\b[[\u008cZm\"ø\u0096ù¤Ü\u00ad¶\u0010_\u0087\u009b\u007fh\u008a»$|\u0012\u008d8\u0006\u000eÄ\\c\u0080\u0098Ýfýa-¶ÌB\u0092Ê°¹?²Æ\f\u0007¡\u0012\u0095#\f3\u008ax¾\u0003d·Ó\u0098H\u0094ís\u001f\u0002.Z\u0003\u0006¯w².Ý\u008eJuÒ×ÈÑî%¼õ\u0005Éý\u009a2uE\u0001\u0012ÎA%\u000e\u008cIk\u009eÇn\nÒñktq}\u0098\u009bÇ@w\u001a<\u008fâ#÷l\u0002_ÚþÆ¸§÷-`üÇfèdÄÀSk\u0003Zn\u000be\u0083\u0090©5Üs\u0094·\u0082¨\"Y¦{û\u0018\u0019\u00027Ó\u0002|\u0082\u009f\u0001«ág\b\tà\u0097Ô÷ÉxOØ\u001f\u0099\u000eß\r\u009e\u0086\u008d\"l\u000b¥6ä\u0011^W\u0004<çìF»s!Ûus<=)\u008f\u009b\u0089î1ï\u0080G\\´@\u008fÎ\u0080½(\u001b1Ehî\u0003+ÞÕO\u0017\u0017\u008aø\r-o]\u0092Oy[\u0013\u009e\"sÿ\u0005lEGUÄË«\u0090ôI[Uf\u009f\u009fÐ\u008f\u00064ç\u0013\u008a^ä\u0097Ì¨\u0099oÊ\u00861\u008aêd±\u0005.ë\u009c\u0014\u0005]×TxÄE\u0001\u009c\u0011XÔ¨Öd;mÎh\u008b§\u0099y}º0døª(Q¡ÛÃVHYrÇ\u00168ît¼:Ë\u0090P\u001e@h\u000bþÁ.;\u001f8S\u000b%3£zvã\u001d\u001eü\fµY¸ëÎ¥QÎÉ\u0019î\u0003ô\u0085\u0096s\u009e\u008b|ÑÒ§\u009e?y\b\u0013h\u0093¦\u0097«ºÔ6]±\u0018j?Üç\u008a¾\u0018Ã\u008dâ\u0012Ül¡\u0001\u00adôôÑuÀ\u007f\u0013ÛY\u0097¦\u001c\u009dÝæH\u0088IÁ'ºå\tËßc=û\u0083ja×ÁyïZÅ\\&\u0089\u0012U\u001d\u0082\u00124£ì+ :\u0001\u0088M:½èÂëdj7HQÚð´zÒ\u0082S«2®e\u0096ùÄ\u008c\u0018Bm\u0081\u0018X\u0085JB8\u007fj\u0007näi\u008aâ±0;Ðf\"{eu\u001b%!yeV¿2/\u0093@¶nÚ®î\u001fÂ\u009dÆïÊ.0#mV&âm\u0011\u0097õay\u001eQN\u0017@·Uj\u0096Ô*\u0013\u0011ÄaQ\u0015¨ý3\u008f¨ÈàÅg)RÙP\u0004NL$\u0083\u008e¶oÌ¡1\u0091XAn´H%N|»)BPß\u0093£\u0094v³)n¸!~\u0017sÑ\u00170j\u0085úp¹\u00124÷:\u009c¢\u008aM\u0095\u001b¸\u001e\u0013\u0013\u0087\b\u0006Á\u008e\u0016t5ðÉ¡\u008d\u0086,\u0094\u009a\u0011\u008d@+4\u008f\u0085 K\u0085r}\u0084\u0010J9\u0017Ù\rÓËDJ¯Ijß\\bó8±\u000bi¯\b©ï÷\u0011[?5Y¤×s¤°\u001e\u0007x±\u0015¯\u0084\u0004§Ô®p:Ümf\u008cï¢9\u007fù0ö³D®dKÖJ\u0086BS¨Ò²á";
      int var19 = "\u008d^T\u0004>Ý¾_ÉÙÈrEø\u0005fö\bê£\u0012Èe\u0097©ÁEµHÁ\u0004\u009e²7'H4\u001d?ìæô\u0007}vS\u0082b\u001c\u008f«\u009d È\u0088£ì$@mN\u0096@þ\u001bjj\u0083è;\u0015\u00980\u0094Û¬\bHe_\\ª9\u008c[;ÕZÔòP\u0085\u008cs8|¸£Ð~[®\u0091î\u0089G\u0007v´H\u001c&I&JÌ\u000fMU8o@Á¯r\u001f]Az\t6Å\r\n\u008bà\u0011Kjû!pFÝ2ªâ\"#\u0000þ\u009e\u0000nº@\u0092#i\u0012Gz\u0001(öÁyj\u00048\u0093ûB\u009eõ\u009f\u0084ÛNÑ!ý¨J>Ô +ü\u0001ß\b\u0084²\u009d\u009dô\b\u0011\u00922Øé³\u0093MØñº\u0096B=F\u0093¡ÖÐ\u000fð\u00102Ç\u008e\u0013õ£twq¶\u008aå¾á\u009e[\u0010Úw\u000e«\u001b\u0080X\u0014i\u0018c¶/»?80z-\bNG[]Ös2%3íÀ\u0012Ö\u0006Wwõâ ÁT\fY\u0089ÛØÜÓÔ¦hSlzL$\u00adM±Cc³qáj(\u009b-SD<lÎ×S\u0005ó Öúbh\u0081lÛ\u009fË£\u001cáa\u0000a8nÁmnD*×\u0080\u0087ß\u0099\u0092P<\u0099Á\u0017\u008a¤:ã\u009aà¤U\u0012O\u001e\u00065\nG x·£3ÿ~\u009e\u0086Ï¥O=ù©6,«æîµÙxãetó\u0003ßÀ¸\u008eÅs\u008b\u0091=§ý\u009e\u009fQfÍÈÈ\u0093;±\u008a+\u0000Ä\u0005AëÚò¡zG XÝ\u00ad\u0002x\u0005±\u0095\báÌ2pÑ1\u009cP[}þûHFªS\u0096)\u008cíÚÓ\u0012PÇ¨%\u00931(\u007f k\f\u009fª7?\u0016ô÷þ!ôêA\u009f,P±\u0085ëLç9\u009bÙ\u001d×\u0081DyÞ¼½\u0080ø\u0083ø½´î÷\u0082â\u008f²X[4\u0004¸y\u0089ä²\u0092Jº¥$eMó\u001a\u0086\u009dS)\u0097C\u0000³\u0007 \u0083\u0016\u0098Í\u009f\u009b+R:\\i¶¹\u0087\u001f/%\u0016ö#Õ__\u009e\u0084*»].á?{P:ÀI¸@µã\u008cB¶ò®\n#Ô&2Ë\u0001 ×¶^¤µ\u0087Öæ ß|\u007f×=\u0096ttEtÑß\u008b\u001f\u0015\u0097Ï>_\u009aª\u0088z\u0080õÿÑ\u009c+@±ù\u0010\\im\u0092~@âZÑi§05\u0087[\u0099\u008dÚ\u0010\u0085ú\u0002Ò®Ô@\u0098êÐû3mõ\u0087 \u0010Õ&Ì|\u0015Æ\u008e\r\u0082µÍ\u001d_\u0000\u0006Q\u0010ûLT`11\u008a\u0014gÆe\u0093\u001a\u0080û\u0019H|\u00004¼i¹È\b[[\u008cZm\"ø\u0096ù¤Ü\u00ad¶\u0010_\u0087\u009b\u007fh\u008a»$|\u0012\u008d8\u0006\u000eÄ\\c\u0080\u0098Ýfýa-¶ÌB\u0092Ê°¹?²Æ\f\u0007¡\u0012\u0095#\f3\u008ax¾\u0003d·Ó\u0098H\u0094ís\u001f\u0002.Z\u0003\u0006¯w².Ý\u008eJuÒ×ÈÑî%¼õ\u0005Éý\u009a2uE\u0001\u0012ÎA%\u000e\u008cIk\u009eÇn\nÒñktq}\u0098\u009bÇ@w\u001a<\u008fâ#÷l\u0002_ÚþÆ¸§÷-`üÇfèdÄÀSk\u0003Zn\u000be\u0083\u0090©5Üs\u0094·\u0082¨\"Y¦{û\u0018\u0019\u00027Ó\u0002|\u0082\u009f\u0001«ág\b\tà\u0097Ô÷ÉxOØ\u001f\u0099\u000eß\r\u009e\u0086\u008d\"l\u000b¥6ä\u0011^W\u0004<çìF»s!Ûus<=)\u008f\u009b\u0089î1ï\u0080G\\´@\u008fÎ\u0080½(\u001b1Ehî\u0003+ÞÕO\u0017\u0017\u008aø\r-o]\u0092Oy[\u0013\u009e\"sÿ\u0005lEGUÄË«\u0090ôI[Uf\u009f\u009fÐ\u008f\u00064ç\u0013\u008a^ä\u0097Ì¨\u0099oÊ\u00861\u008aêd±\u0005.ë\u009c\u0014\u0005]×TxÄE\u0001\u009c\u0011XÔ¨Öd;mÎh\u008b§\u0099y}º0døª(Q¡ÛÃVHYrÇ\u00168ît¼:Ë\u0090P\u001e@h\u000bþÁ.;\u001f8S\u000b%3£zvã\u001d\u001eü\fµY¸ëÎ¥QÎÉ\u0019î\u0003ô\u0085\u0096s\u009e\u008b|ÑÒ§\u009e?y\b\u0013h\u0093¦\u0097«ºÔ6]±\u0018j?Üç\u008a¾\u0018Ã\u008dâ\u0012Ül¡\u0001\u00adôôÑuÀ\u007f\u0013ÛY\u0097¦\u001c\u009dÝæH\u0088IÁ'ºå\tËßc=û\u0083ja×ÁyïZÅ\\&\u0089\u0012U\u001d\u0082\u00124£ì+ :\u0001\u0088M:½èÂëdj7HQÚð´zÒ\u0082S«2®e\u0096ùÄ\u008c\u0018Bm\u0081\u0018X\u0085JB8\u007fj\u0007näi\u008aâ±0;Ðf\"{eu\u001b%!yeV¿2/\u0093@¶nÚ®î\u001fÂ\u009dÆïÊ.0#mV&âm\u0011\u0097õay\u001eQN\u0017@·Uj\u0096Ô*\u0013\u0011ÄaQ\u0015¨ý3\u008f¨ÈàÅg)RÙP\u0004NL$\u0083\u008e¶oÌ¡1\u0091XAn´H%N|»)BPß\u0093£\u0094v³)n¸!~\u0017sÑ\u00170j\u0085úp¹\u00124÷:\u009c¢\u008aM\u0095\u001b¸\u001e\u0013\u0013\u0087\b\u0006Á\u008e\u0016t5ðÉ¡\u008d\u0086,\u0094\u009a\u0011\u008d@+4\u008f\u0085 K\u0085r}\u0084\u0010J9\u0017Ù\rÓËDJ¯Ijß\\bó8±\u000bi¯\b©ï÷\u0011[?5Y¤×s¤°\u001e\u0007x±\u0015¯\u0084\u0004§Ô®p:Ümf\u008cï¢9\u007fù0ö³D®dKÖJ\u0086BS¨Ò²á"
         .length();
      char var16 = 'H';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new String[30];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "Ïè½\u007fîÆ\u0080ia\u001eQ}Y\u0001Lñ02G3ù\u0082'Û\u0085û\u0015ñæI¦(";
                     int var5 = "Ïè½\u007fîÆ\u0080ia\u001eQ}Y\u0001Lñ02G3ù\u0082'Û\u0085û\u0015ñæI¦(".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    h = var6;
                                    i = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "*\bõ¦f\u001dkM\u000eç\u0085s_[X\u008f";
                                 var5 = "*\bõ¦f\u001dkM\u000eç\u0085s_[X\u008f".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "ÉÃt\u0094\u009d'\bü ÏäY¡×DbòÂÒî06z÷£@I m>ÚvoÃ|°XÏæ\u009dZÆî\u0088£Ü\u009f0§{K´\u0099ãëM8é\u001cøÕX\u001eOD.3`@å}`¢c\nOb¸\u0093\u0097Ù;Ã\u0086T¾aÏD$H\u000e\u0084Y\u0014Èe×\u0094¥\u0019\u009bÎÜËù21jÒ6o\u0083";
                  var19 = "ÉÃt\u0094\u009d'\bü ÏäY¡×DbòÂÒî06z÷£@I m>ÚvoÃ|°XÏæ\u009dZÆî\u0088£Ü\u009f0§{K´\u0099ãëM8é\u001cøÕX\u001eOD.3`@å}`¢c\nOb¸\u0093\u0097Ù;Ã\u0086T¾aÏD$H\u000e\u0084Y\u0014Èe×\u0094¥\u0019\u009bÎÜËù21jÒ6o\u0083"
                     .length();
                  var16 = '8';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9504;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_B90E68", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B90E68" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20311;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_B90E68", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B90E68" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 4;
               case 1 -> 41;
               case 2 -> 3;
               case 3 -> 42;
               case 4 -> 37;
               case 5 -> 9;
               case 6 -> 7;
               case 7 -> 22;
               case 8 -> 11;
               case 9 -> 59;
               case 10 -> 5;
               case 11 -> 40;
               case 12 -> 0;
               case 13 -> 15;
               case 14 -> 8;
               case 15 -> 26;
               case 16 -> 25;
               case 17 -> 52;
               case 18 -> 17;
               case 19 -> 53;
               case 20 -> 46;
               case 21 -> 35;
               case 22 -> 47;
               case 23 -> 44;
               case 24 -> 49;
               case 25 -> 14;
               case 26 -> 16;
               case 27 -> 18;
               case 28 -> 6;
               case 29 -> 39;
               case 30 -> 36;
               case 31 -> 24;
               case 32 -> 1;
               case 33 -> 2;
               case 34 -> 43;
               case 35 -> 19;
               case 36 -> 57;
               case 37 -> 34;
               case 38 -> 54;
               case 39 -> 33;
               case 40 -> 48;
               case 41 -> 12;
               case 42 -> 61;
               case 43 -> 63;
               case 44 -> 13;
               case 45 -> 50;
               case 46 -> 45;
               case 47 -> 10;
               case 48 -> 56;
               case 49 -> 21;
               case 50 -> 29;
               case 51 -> 62;
               case 52 -> 28;
               case 53 -> 58;
               case 54 -> 23;
               case 55 -> 27;
               case 56 -> 51;
               case 57 -> 60;
               case 58 -> 30;
               case 59 -> 55;
               case 60 -> 20;
               case 61 -> 32;
               case 62 -> 38;
               default -> 31;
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
      k[0] = "t/PKiZh5R\u0017sNx6\u0019\u0006t]~sD\u0000o[r3PKHJo)^\u000b|";
      k[1] = boolean.class;
      l[1] = "java/lang/Boolean";
      k[2] = "Y\"$YLhY\"3\u0005@gCi3\u001b@rD\u0018bB\u00192";
      k[3] = int.class;
      l[3] = "java/lang/Integer";
      k[4] = "aD\f@?\u0013nQTtC4";
      k[5] = "\u0015mI?:6\u001ebXpG.\reQ9";
      k[6] = "mPU+\u0007MqJWw\u001dYaI\u001cf\u0019QgLF+\u001cUrN\u001c¿";
      k[7] = "Zd%x\u0002[F~'$\u0018OV}l5\u001f\\P8!9\u001dCTx&x1LFb07\u0013Zvy/;\u0011@Q";
      k[8] = "@S\u0003i4\u00145s\bf%[Hk\u001ba,\u0012 ";
      k[9] = void.class;
      l[9] = "java/lang/Void";
      k[10] = "\u0016_|s9\u0003\u0016_k/5\f\f\u0014k15\u0019\u000be:haR";
      k[11] = "\"P!dx/>J#8b;.Ih)f3(L2dk*$\f3#$-$L\"%}t\u001aK(.e-\u001bK#=B;#F*/x\u0018,Q#";
      k[12] = "j\u0014|A.\u0011j\u0014k\u001d\"\u001ep_k\u0003\"\u000bw.=]vH";
      k[13] = "gc?\u0014dOgc(Hh@}((VhUzYy\u000f?\u0017";
      k[14] = "&K/FDT:Q-\u001a^@*Rf\u000bZH,W<F_L9Uf©";
      k[15] = "3W/m\u0003&/M-1\u00192?Nf \u001d:9K<m\u0018>,Ifғ";
      k[16] = "W6=D]\bW6*\u0018Q\u0007M}*\u0006Q\u0012J\fx_\u0001";
      k[17] = "\u00076\u001c\u00159|1\u0013\u001c\u0015. =\u001c\u0006^.>=\t\u0001/\u007fgjKI";
      k[18] = "$26O\u000e;/='\u0000o5$6#Z";
      k[19] = "@\\\u000bD[B\u0011V\r+Ծ<\u0017^E\u0016BG\u0015\u0000\u0019T?";
      k[20] = "p% \u0016{{&&$V\u0014g$>#\u000exUr|zR%\u0002ssz\u0017vb8+*R\u0014;.!<\u0006mm-%|i";
      k[21] = "\\=R{\u001ai\u0002nI(qb\u001d9^m\u001c\t\\2VxKt\u001e4Wrq2\u000e1]z\u0011l]*\u000e\u0011";
      k[22] = "y\u0004cjXv2\n3j'.$\u001ajaK\u001csY47\u001cKr\u0000ko\u001d60\u0006je'{+\u000ffy\u001a0%_f\u0006";
      k[23] = "p\u000e<bQ\u0014\"\u000f8p0ȻLN`mY_1\fflSe";
      k[24] = "\u0010>?\u000bSBM=\"\u001b\"\u0011@,\u0006\u0012C\u0011W-4v\u001f\u001a\\ #\n\u001f\nA OHGAU->\u0015D\u001e\u0011@";
      k[25] = "\u0001!^Py\u0014W\"Z\u0010\u0016\bU:]Hz:\u0001~\f\u0012&m\u0007$D\u0017xTH*E\u0014\u0016T_%B@o\u0002\\!\u0002/";
      k[26] = "_AUn1Z\r\u001c\u0014i]Ϥ6K\u001326\u0001KZV*/";
      k[27] = "\u001f\u0002b7=&]\u0019g,E` A8',v]\u0003>&&L\u001b\u001c?/\u007f1Y\u001a>%E";
      k[28] = "CJn\u0014c3\bD>\u0014\u001ck\u001eTg\u001fpYI\u00179I\"\u000eJOd\u0007sw\u001cL`G\u001c>\u0011Ak\u0007!u\u001f\u0011kx";
      k[29] = "\u0017Z\u0019\u0012'\u001e\\TI\u0012XFJD\u0010\u00194t\u001e\u0000@Cb#\u0016]\u0016NcOBD\u0019\u001fX\u0013EQ\u001c\u0001eXK\u0001\u001c~";
      k[30] = "\u0004[\u0013<{OPB\u001cm@FXB\u0015k,t\t\u0005I3x#\u000eX\u0014ez^L^\u0015o@\u0013WW\u0019s}XY\u0007\u0019\f";
      k[31] = "\u0003B,Q\u0016\r\u001a\u0007 MdӄjE4M\r\b\u0017\u00072L\u00072Q\u00183E^O\u0013\u001e2Od";
      k[32] = "j\u0003&+\u0005H8^g,iJ\u0003\b8~\u0014L:\u001c`b\u0015#i\u00062m\u0006\u001a}^.li";
      k[33] = "RO\u001a\u007fE\u000f\u0003E\u001c\u0010ǅq\u0005MT-\\\n\u0007\u0013\bo!OYL\u001c}P\u0012Z\u0013X\u0010";
      k[34] = "ilY#h/?o]c\u000781f^0Pll0\u0004d\u0007o7hE3~94l\u0005";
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
               var12 = n(1269374500196568L, 0L);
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
               var23 = n(1269374500196568L, 0L);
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
               var23 = n(1269374500196568L, 0L);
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
         if (var8 != 'J' && var8 != 'h' && var8 != 210 && var8 != 163) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B90E68" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
