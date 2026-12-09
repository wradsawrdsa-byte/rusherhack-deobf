package org.rusherhack.client.impl;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.local.LocalAccess;

public final class C_EEDB4F extends URLClassLoader {
   private final HashMap<String, byte[]> ȓ;
   private final File ľ;
   private static final boolean ӥ;
   private final HashMap<String, byte[]> Z;
   private static final long a = C_D10D50.a(5746426112009406905L, 5064615799713962954L, MethodHandles.lookup().lookupClass()).a(186083259619774L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[69];
   private static final String[] i = new String[69];

   public IPlugin ă(C_86EDD6 var1) {
      long var2 = a ^ 95058619499089L;
      long var10001 = 5311864824093904607L;
      String var5 = var1.ɻ();
      String var9 = C_82420B.a(var5);
      long var10002 = 5311828356217390364L;
      Class var7 = this.loadClass(var9);
      int var10 = 3 ^ 3;
      boolean var10003 = true;
      Class[] var11 = new Class[var10];
      var10003 = true;
      Constructor var8 = c<"M">(var7, var11, 5311109214390389939L, var2);
      int var12 = 2 & 5;
      var10003 = true;
      Object[] var13 = new Object[var12];
      var10003 = true;
      return (IPlugin)c<"M">(var8, var13, 5309958285317459288L, var2);
   }

   public C_EEDB4F(File var1) {
      long var2 = a ^ 59500976021331L;
      String var10001 = var1.getName();
      int var10002 = 8500;
      long var10003 = 2015546414308569147L ^ var2;
      var10001 = "RusherHack-Plugin/" + var10001;
      var10002 = 5 >> 3;
      boolean var10004 = true;
      URL[] var9 = new URL[var10002];
      var10004 = true;
      super(var10001, var9, C_D4316F.class.getClassLoader());
      this.ȓ = new HashMap<>();
      this.Z = new HashMap<>();
      this.ľ = var1;
      long var7 = -3119046437683651942L;
      this.ȃ();
   }

   private void ȃ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_EEDB4F.a J
      // 003: ldc2_w 121399718887405
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 8362191837594076805
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_86EDD6.Η ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 6
      // 015: new java/util/jar/JarFile
      // 018: dup
      // 019: aload 6
      // 01b: ldc2_w 8365099758343330170
      // 01e: lload 1
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_EEDB4F.ľ Ljava/io/File;
      // 024: invokespecial java/util/jar/JarFile.<init> (Ljava/io/File;)V
      // 027: astore 7
      // 029: aload 7
      // 02b: ldc2_w 8361767654316192150
      // 02e: lload 1
      // 02f: pop2
      // 030: pop2
      // 031: invokevirtual java/util/jar/JarFile.entries ()Ljava/util/Enumeration;
      // 034: astore 5
      // 036: aload 5
      // 038: ldc2_w 8365014959731443855
      // 03b: lload 1
      // 03c: pop2
      // 03d: pop2
      // 03e: invokeinterface java/util/Enumeration.hasMoreElements ()Z 1
      // 043: ifeq 253
      // 046: iload 3
      // 047: ifne 25e
      // 04a: goto 05a
      // 04d: ldc2_w 8361345072266205378
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: checkcast java/lang/Throwable
      // 056: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 059: athrow
      // 05a: aload 5
      // 05c: ldc2_w 8364961798097920562
      // 05f: lload 1
      // 060: pop2
      // 061: pop2
      // 062: invokeinterface java/util/Enumeration.nextElement ()Ljava/lang/Object; 1
      // 067: checkcast java/util/zip/ZipEntry
      // 06a: dup
      // 06b: astore 0
      // 06c: ldc2_w 8363004778138164912
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual java/util/zip/ZipEntry.isDirectory ()Z
      // 075: ifeq 08a
      // 078: aload 5
      // 07a: goto 038
      // 07d: ldc2_w 8361345072266205378
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: checkcast java/lang/Throwable
      // 086: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 089: athrow
      // 08a: aload 7
      // 08c: aload 0
      // 08d: ldc2_w 8361435257266239753
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/util/zip/ZipEntry
      // 096: invokevirtual java/util/jar/JarFile.getInputStream (Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;
      // 099: astore 4
      // 09b: aload 4
      // 09d: ldc2_w 8362090931124803259
      // 0a0: lload 1
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual java/io/InputStream.readAllBytes ()[B
      // 0a6: astore 8
      // 0a8: aload 0
      // 0a9: ldc2_w 8362780065298107550
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 0b2: iload 3
      // 0b3: ifne 190
      // 0b6: sipush 2450
      // 0b9: ldc2_w 3265909698928359466
      // 0bc: lload 1
      // 0bd: lxor
      // 0be: pop2
      // 0bf: pop
      // 0c0: ldc "cB!@>R"
      // 0c2: ldc2_w 8361685400583202625
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/String
      // 0cb: ldc2_w 8361262806981953793
      // 0ce: lload 1
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/CharSequence
      // 0d4: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0d7: ifeq 170
      // 0da: goto 0ea
      // 0dd: ldc2_w 8361345072266205378
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/Throwable
      // 0e6: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e9: athrow
      // 0ea: aload 0
      // 0eb: ldc2_w 8362780065298107550
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 0f4: bipush 2
      // 0f5: bipush 5
      // 0f6: iand
      // 0f7: bipush 1
      // 0f8: dup
      // 0f9: pop2
      // 0fa: aload 0
      // 0fb: ldc2_w 8362780065298107550
      // 0fe: lload 1
      // 0ff: pop2
      // 100: pop2
      // 101: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 104: ldc2_w 8361000981200358137
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual java/lang/String.length ()I
      // 10d: sipush 17340
      // 110: ldc2_w 8960126928469338115
      // 113: lload 1
      // 114: lxor
      // 115: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/C_EEDB4F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: bipush 1
      // 11b: dup
      // 11c: pop2
      // 11d: isub
      // 11e: ldc2_w 8363078612669295376
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 127: sipush 399
      // 12a: ldc2_w 8455441193587337778
      // 12d: lload 1
      // 12e: lxor
      // 12f: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/C_EEDB4F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: sipush 28815
      // 13a: ldc2_w 8321403803332090675
      // 13d: lload 1
      // 13e: lxor
      // 13f: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/C_EEDB4F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: bipush 1
      // 145: dup
      // 146: pop2
      // 147: ldc2_w 8359146577206743443
      // 14a: lload 1
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 150: astore 9
      // 152: aload 4
      // 154: aload 6
      // 156: ldc2_w 8361571127755290052
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: getfield org/rusherhack/client/impl/C_EEDB4F.ȓ Ljava/util/HashMap;
      // 15f: aload 9
      // 161: aload 8
      // 163: ldc2_w 8365259993369589869
      // 166: lload 1
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 16c: pop
      // 16d: goto 193
      // 170: aload 6
      // 172: ldc2_w 8362878179230137458
      // 175: lload 1
      // 176: pop2
      // 177: pop2
      // 178: getfield org/rusherhack/client/impl/C_EEDB4F.Z Ljava/util/HashMap;
      // 17b: aload 0
      // 17c: ldc2_w 8362780065298107550
      // 17f: lload 1
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 185: aload 8
      // 187: ldc2_w 8365259993369589869
      // 18a: lload 1
      // 18b: pop2
      // 18c: pop2
      // 18d: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 190: pop
      // 191: aload 4
      // 193: ifnull 036
      // 196: aload 4
      // 198: ldc2_w 8362539104356342626
      // 19b: lload 1
      // 19c: pop2
      // 19d: pop2
      // 19e: invokevirtual java/io/InputStream.close ()V
      // 1a1: goto 036
      // 1a4: astore 8
      // 1a6: aload 4
      // 1a8: iload 3
      // 1a9: ifne 1c1
      // 1ac: ifnull 1e2
      // 1af: goto 1bf
      // 1b2: ldc2_w 8361345072266205378
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast java/lang/Throwable
      // 1bb: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1be: athrow
      // 1bf: aload 4
      // 1c1: ldc2_w 8362539104356342626
      // 1c4: lload 1
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: invokevirtual java/io/InputStream.close ()V
      // 1ca: aload 8
      // 1cc: iload 3
      // 1cd: ifeq 1e4
      // 1d0: astore 9
      // 1d2: aload 8
      // 1d4: aload 9
      // 1d6: ldc2_w 8364887582852783451
      // 1d9: lload 1
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/Throwable
      // 1df: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 1e2: aload 8
      // 1e4: athrow
      // 1e5: astore 4
      // 1e7: ldc2_w 8362924775639533044
      // 1ea: lload 1
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 1f0: sipush 21787
      // 1f3: ldc2_w 8869056478748861606
      // 1f6: lload 1
      // 1f7: lxor
      // 1f8: pop2
      // 1f9: pop
      // 1fa: ldc_w "Error loading file {0} in plugin {1}"
      // 1fd: ldc2_w 8362232901028714422
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: checkcast java/lang/String
      // 206: bipush 3
      // 207: bipush 1
      // 208: dup
      // 209: pop2
      // 20a: anewarray 72
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: dup
      // 211: bipush 5
      // 212: bipush 3
      // 213: ishr
      // 214: bipush 1
      // 215: dup
      // 216: pop2
      // 217: aload 0
      // 218: ldc2_w 8362780065298107550
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: invokevirtual java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 221: aastore
      // 222: dup
      // 223: bipush 2
      // 224: bipush 3
      // 225: ixor
      // 226: dup
      // 227: dup
      // 228: pop2
      // 229: aload 6
      // 22b: ldc2_w 8365099758343330170
      // 22e: lload 1
      // 22f: pop2
      // 230: pop2
      // 231: getfield org/rusherhack/client/impl/C_EEDB4F.ľ Ljava/io/File;
      // 234: ldc2_w 8362700550328048532
      // 237: lload 1
      // 238: pop2
      // 239: pop2
      // 23a: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 23d: aastore
      // 23e: dup
      // 23f: bipush 2
      // 240: bipush 1
      // 241: dup
      // 242: pop2
      // 243: aload 4
      // 245: aastore
      // 246: ldc2_w 8362349101426294772
      // 249: lload 1
      // 24a: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_EEDB4F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: iload 3
      // 250: ifeq 036
      // 253: aload 7
      // 255: ldc2_w 8363138223331241378
      // 258: lload 1
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual java/util/zip/ZipFile.close ()V
      // 25e: return
      // 25f: astore 5
      // 261: aload 7
      // 263: ldc2_w 8363138223331241378
      // 266: lload 1
      // 267: pop2
      // 268: pop2
      // 269: invokevirtual java/util/zip/ZipFile.close ()V
      // 26c: aload 5
      // 26e: iload 3
      // 26f: ifeq 283
      // 272: astore 0
      // 273: aload 5
      // 275: dup
      // 276: aload 0
      // 277: ldc2_w 8364887582852783451
      // 27a: lload 1
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast java/lang/Throwable
      // 280: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 283: athrow
      // 284: astore 7
      // 286: ldc2_w 8362924775639533044
      // 289: lload 1
      // 28a: pop2
      // 28b: pop2
      // 28c: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 28f: sipush 22442
      // 292: ldc2_w 292421419565835800
      // 295: lload 1
      // 296: lxor
      // 297: pop2
      // 298: pop
      // 299: ldc_w "Error loading assets for plugin {0}"
      // 29c: ldc2_w 8361685400583202625
      // 29f: lload 1
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: checkcast java/lang/String
      // 2a5: pop
      // 2a6: ldc_w ".class"
      // 2a9: bipush 2
      // 2aa: bipush 1
      // 2ab: dup
      // 2ac: pop2
      // 2ad: anewarray 72
      // 2b0: bipush 1
      // 2b1: dup
      // 2b2: pop2
      // 2b3: dup
      // 2b4: bipush 3
      // 2b5: bipush 2
      // 2b6: ishr
      // 2b7: bipush 1
      // 2b8: dup
      // 2b9: pop2
      // 2ba: aload 6
      // 2bc: ldc2_w 8365099758343330170
      // 2bf: lload 1
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: getfield org/rusherhack/client/impl/C_EEDB4F.ľ Ljava/io/File;
      // 2c5: ldc2_w 8362700550328048532
      // 2c8: lload 1
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 2ce: aastore
      // 2cf: dup
      // 2d0: bipush 3
      // 2d1: bipush 5
      // 2d2: iand
      // 2d3: dup
      // 2d4: dup
      // 2d5: pop2
      // 2d6: aload 7
      // 2d8: aastore
      // 2d9: ldc2_w 8362349101426294772
      // 2dc: lload 1
      // 2dd: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_EEDB4F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: return
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      long var2 = a ^ 12458858406654L;
      String var5 = var1;

      try {
         long var7 = -6261429030180057086L;
         if (ӥ) {
            var7 = -6260998561383311129L;
            short var10002 = 25811;
            long var10003 = 5184449503128029299L ^ var2;
            String var10 = "PluginClassLoader getResourceAsStream: " + var5;
            long var11 = -6260750086287257436L;
            C_D4316F.Ԥ.info(var10);
         }
      } catch (class_151 var4) {
         long var10001 = -6261672301752154671L;
         throw a((Throwable)var4);
      }

      return super.getResourceAsStream(var1);
   }

   static {
      long var20 = a ^ 106745921972942L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[13];
      int var16 = 0;
      String var15 = "®\u009eo¶;ûî9\u0018ì¾ö\u009fÜgS\u009b¦p½\u0018\u0000ý\u0080(Ï\u0084²Åó\u0013q(¬ h\u000eÇdDêÆ\u0095\u008aÊn\b¬\u0010¶.@æ\u0087U\u0092î\u0017¼>.PSIiHw5ÁöýÊdõ½Þ | \u0088\u0082ßg¾G»L®\u0093n\r\u009c9ÁW$\th\u0005\u0099\u0016\u0084.\\÷\u0016TÈ\u001d>\u001d]ø\thÐhP £b\u008c\u0097\\\u001eÀs\u009dmF¬ïÚMÂuµD\u0010n?ydº¢¨9åû9S\u000f\u0014\"ô@\u001aJÔX)VNâ¨\u0004hÂ+ã\u001f1öEKü\u0097K\u001c\u0000¦\u008e2¡ÇØ÷!ìj\u0098\u009ed\u000e\u0086ð\u0012Òçj\u0014É\u000bF¤²^\u008a\u008a\u0012¥%EóÉIÊ\u0084x\u0081\u0010¹¢ZÚÅõo¦ª<»¼\"c\u001f\u0018(²}©ªDö Una¡\u0016\u001b$\rvHïrÈ£F\u0095\u0004Þ1çÕô.çalY:'n=x\u00128Ðw:@QR¦Ó+{\u0005qTÇ\u000b\u0011nTû©ÞÉï¬tª¦\u0080Ë¦2C®Óö.Ûõ\u0003C\u0093¶£\u0017#.§Ó\u0004\u000e¦\u0089í\u0011\u00adf(\u007fµL\b\"\u0098\u0001<|U\u008a7I\u009fG¤\u009f\u009bQÎù8zSX.\u009dOÐ¬.\u0011\u0087¬\u0007\u009b$cùu8\u007f\n\bÔw\u0004¾ÃË\u0083d\u008e±mc\"?M¥çe\u0017\u0083Æ\u0002\u0092-¡·\t2ÀâÚZx^îcEy\u0012µÜ}M\u0085\tÁ*Èª\u008f²ã%@_F÷3Ô\u0081u=û¿Ñ¬!8D\u0018¢\u0097Ã$Qì\fñ\u001fþñjVÒsý«±ËÌ\rï±5(¼\u009e\u0002u²íÈ\u0090}\u0091sE_i¦ùÐïï\u001cÛÂó";
      int var17 = "®\u009eo¶;ûî9\u0018ì¾ö\u009fÜgS\u009b¦p½\u0018\u0000ý\u0080(Ï\u0084²Åó\u0013q(¬ h\u000eÇdDêÆ\u0095\u008aÊn\b¬\u0010¶.@æ\u0087U\u0092î\u0017¼>.PSIiHw5ÁöýÊdõ½Þ | \u0088\u0082ßg¾G»L®\u0093n\r\u009c9ÁW$\th\u0005\u0099\u0016\u0084.\\÷\u0016TÈ\u001d>\u001d]ø\thÐhP £b\u008c\u0097\\\u001eÀs\u009dmF¬ïÚMÂuµD\u0010n?ydº¢¨9åû9S\u000f\u0014\"ô@\u001aJÔX)VNâ¨\u0004hÂ+ã\u001f1öEKü\u0097K\u001c\u0000¦\u008e2¡ÇØ÷!ìj\u0098\u009ed\u000e\u0086ð\u0012Òçj\u0014É\u000bF¤²^\u008a\u008a\u0012¥%EóÉIÊ\u0084x\u0081\u0010¹¢ZÚÅõo¦ª<»¼\"c\u001f\u0018(²}©ªDö Una¡\u0016\u001b$\rvHïrÈ£F\u0095\u0004Þ1çÕô.çalY:'n=x\u00128Ðw:@QR¦Ó+{\u0005qTÇ\u000b\u0011nTû©ÞÉï¬tª¦\u0080Ë¦2C®Óö.Ûõ\u0003C\u0093¶£\u0017#.§Ó\u0004\u000e¦\u0089í\u0011\u00adf(\u007fµL\b\"\u0098\u0001<|U\u008a7I\u009fG¤\u009f\u009bQÎù8zSX.\u009dOÐ¬.\u0011\u0087¬\u0007\u009b$cùu8\u007f\n\bÔw\u0004¾ÃË\u0083d\u008e±mc\"?M¥çe\u0017\u0083Æ\u0002\u0092-¡·\t2ÀâÚZx^îcEy\u0012µÜ}M\u0085\tÁ*Èª\u008f²ã%@_F÷3Ô\u0081u=û¿Ñ¬!8D\u0018¢\u0097Ã$Qì\fñ\u001fþñjVÒsý«±ËÌ\rï±5(¼\u009e\u0002u²íÈ\u0090}\u0091sE_i¦ùÐïï\u001cÛÂó"
         .length();
      char var14 = '0';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var39 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var39;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new String[13];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "Òc\u0088\u0001i²¨\u0011þ¶\f\u009a\u009aÄY\f\u0010-Kìçbñ2";
                     int var5 = "Òc\u0088\u0001i²¨\u0011þ¶\f\u009a\u009aÄY\f\u0010-Kìçbñ2".length();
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
                        byte var50 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     short var27 = 23696;
                     long var34 = 4142652074858117132L ^ var20;
                     long var35 = 7001307338095784546L;
                     short var36 = 18028;
                     long var43 = 6460165516953641715L ^ var20;
                     long var44 = 7002976442358858389L;
                     long var45 = 7002792760967233551L;
                     String var28 = System.getProperty("rusherhack.pluginDebug", "false");
                     var36 = 30946;
                     long var46 = 7141652351509814395L ^ var20;
                     long var47 = 7001307338095784546L;
                     long var48 = 7001082393762548784L;
                     ӥ = var28.equals("true");
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var39;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "dX¬\u0016ÄUÇ\u0086»hÅ²\u009dÙÒ\u0004^\u001a\u0002«D\u009a;#I±ð'n¯\u0006z\u0010\u008aÍ\u009fcQcä\u001cË\u0014ì\u0088ÍH\u0082\u0011)õfM§dÂÞ\u008aq\u0097\u009d\u0003\tr81lë\u0090±\u0019\u009a.\u0081M¯¤\u0004|/laE×¼\u000e[\u000eú\"UÖª[ \u00ad>ðà)íp\u0083\u000bÃXB¹\u0096ìl\u0095åXÞ4Ð`õe¸";
                  var17 = "dX¬\u0016ÄUÇ\u0086»hÅ²\u009dÙÒ\u0004^\u001a\u0002«D\u009a;#I±ð'n¯\u0006z\u0010\u008aÍ\u009fcQcä\u001cË\u0014ì\u0088ÍH\u0082\u0011)õfM§dÂÞ\u008aq\u0097\u009d\u0003\tr81lë\u0090±\u0019\u009a.\u0081M¯¤\u0004|/laE×¼\u000e[\u000eú\"UÖª[ \u00ad>ðà)íp\u0083\u000bÃXB¹\u0096ìl\u0095åXÞ4Ð`õe¸"
                     .length();
                  var14 = '@';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public URL findResource(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_EEDB4F.a J
      // 03: ldc2_w 115819433177269
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -335021517263267143
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_86EDD6.ѱ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -337332941276003767
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/C_EEDB4F.ӥ Z
      // 20: iload 4
      // 22: ifeq 9a
      // 25: ifeq 71
      // 28: goto 38
      // 2b: ldc2_w -337365123069814886
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/lang/Throwable
      // 34: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 37: athrow
      // 38: ldc2_w -335776585045226836
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 41: aload 0
      // 42: sipush 18556
      // 45: ldc2_w 2123644262391805599
      // 48: lload 2
      // 49: lxor
      // 4a: pop2
      // 4b: pop
      // 4c: ldc_w "PluginClassLoader findResource: "
      // 4f: swap
      // 50: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 55: ldc2_w -336016297267412241
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast java/lang/String
      // 5e: invokevirtual org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 61: goto 71
      // 64: ldc2_w -337365123069814886
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: checkcast java/lang/Throwable
      // 6d: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 70: athrow
      // 71: aload 1
      // 72: iload 4
      // 74: ifeq e7
      // 77: ldc2_w -335819049599356118
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: getfield org/rusherhack/client/impl/C_EEDB4F.Z Ljava/util/HashMap;
      // 80: aload 0
      // 81: ldc2_w -337654879899475378
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 8a: goto 9a
      // 8d: ldc2_w -337365123069814886
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/lang/Throwable
      // 96: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 99: athrow
      // 9a: ifeq e6
      // 9d: new java/net/URL
      // a0: dup
      // a1: sipush 25379
      // a4: ldc2_w 6013234049811471822
      // a7: lload 2
      // a8: lxor
      // a9: pop2
      // aa: pop
      // ab: ldc_w "rusherhack_plugin_resource"
      // ae: ldc2_w -336475041664067346
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: checkcast java/lang/String
      // b7: aconst_null
      // b8: bipush -1
      // b9: bipush 1
      // ba: dup
      // bb: pop2
      // bc: new org/rusherhack/client/impl/C_244795
      // bf: aload 0
      // c0: dup_x1
      // c1: dup
      // c2: pop2
      // c3: dup
      // c4: aload 1
      // c5: invokespecial org/rusherhack/client/impl/C_244795.<init> (Lorg/rusherhack/client/impl/C_EEDB4F;)V
      // c8: invokespecial java/net/URL.<init> (Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/net/URLStreamHandler;)V
      // cb: areturn
      // cc: ldc2_w -337365123069814886
      // cf: lload 2
      // d0: pop2
      // d1: pop2
      // d2: checkcast java/lang/Throwable
      // d5: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // d8: athrow
      // d9: astore 5
      // db: aload 5
      // dd: ldc2_w -336255831412971233
      // e0: lload 2
      // e1: pop2
      // e2: pop2
      // e3: invokevirtual java/lang/Throwable.printStackTrace ()V
      // e6: aload 1
      // e7: aload 0
      // e8: invokespecial java/net/URLClassLoader.findResource (Ljava/lang/String;)Ljava/net/URL;
      // eb: areturn
   }

   @Nullable
   @Override
   public URL getResource(String var1) {
      long var2 = a ^ 97342781904145L;
      String var5 = var1;

      try {
         long var7 = 2230896603428235245L;
         if (ӥ) {
            var7 = 2230167092693282568L;
            short var10002 = 22391;
            long var10003 = 7566587568268348466L ^ var2;
            String var10 = "PluginClassLoader getResource: " + var5;
            long var11 = 2229857045004265291L;
            C_D4316F.Ԥ.info(var10);
         }
      } catch (class_151 var4) {
         long var10001 = 2230761668241175102L;
         throw a((Throwable)var4);
      }

      return super.getResource(var1);
   }

   @Override
   public Class<?> loadClass(String var1) {
      long var2 = a ^ 139341397779307L;
      String var5 = var1;

      try {
         long var7 = -6300647382306745961L;
         if (ӥ) {
            var7 = -6302502813879232142L;
            short var10002 = 8852;
            long var10003 = 5964888208350433196L ^ var2;
            String var10 = "PluginClassLoader loadClass: " + var5;
            long var11 = -6302738090556780239L;
            C_D4316F.Ԥ.info(var10);
         }
      } catch (class_151 var4) {
         long var10001 = -6300703169320516540L;
         throw a((Throwable)var4);
      }

      int var12 = 3 >> 2;
      boolean var10004 = true;
      return super.loadClass(C_82420B.a(var1), (boolean)var12);
   }

   @Override
   public void close() {
      super.close();
   }

   @Override
   public Class<?> findClass(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_EEDB4F.a J
      // 03: ldc2_w 23743296892292
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2767672501818607496
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_86EDD6.ѱ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 2765475927992180600
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/C_EEDB4F.ӥ Z
      // 20: iload 4
      // 22: ifeq 9a
      // 25: ifeq 71
      // 28: goto 38
      // 2b: ldc2_w 2765224444543339179
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/lang/Throwable
      // 34: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 37: athrow
      // 38: ldc2_w 2767013610501085085
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 41: aload 0
      // 42: sipush 14439
      // 45: ldc2_w 1687575547260361662
      // 48: lload 2
      // 49: lxor
      // 4a: pop2
      // 4b: pop
      // 4c: ldc_w "PluginClassLoader findClass: "
      // 4f: swap
      // 50: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 55: ldc2_w 2767257716337975262
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast java/lang/String
      // 5e: invokevirtual org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 61: goto 71
      // 64: ldc2_w 2765224444543339179
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: checkcast java/lang/Throwable
      // 6d: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 70: athrow
      // 71: aload 1
      // 72: iload 4
      // 74: ifeq cd
      // 77: ldc2_w 2766124218022913965
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: getfield org/rusherhack/client/impl/C_EEDB4F.ȓ Ljava/util/HashMap;
      // 80: aload 0
      // 81: ldc2_w 2765514059469094783
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 8a: goto 9a
      // 8d: ldc2_w 2765224444543339179
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/lang/Throwable
      // 96: invokestatic org/rusherhack/client/impl/C_EEDB4F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 99: athrow
      // 9a: ifeq cc
      // 9d: aload 1
      // 9e: ldc2_w 2766124218022913965
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: getfield org/rusherhack/client/impl/C_EEDB4F.ȓ Ljava/util/HashMap;
      // a7: aload 0
      // a8: ldc2_w 2766157660557174618
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // b1: checkcast [B
      // b4: astore 5
      // b6: aload 1
      // b7: aload 0
      // b8: bipush 3
      // b9: bipush 3
      // ba: ixor
      // bb: bipush 1
      // bc: dup
      // bd: pop2
      // be: aload 5
      // c0: dup_x1
      // c1: arraylength
      // c2: ldc2_w 2765907822369351798
      // c5: lload 2
      // c6: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)Ljava/lang/Class; bsm=org/rusherhack/client/impl/C_EEDB4F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: areturn
      // cc: aload 1
      // cd: aload 0
      // ce: invokespecial java/net/URLClassLoader.findClass (Ljava/lang/String;)Ljava/lang/Class;
      // d1: areturn
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17855;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_EEDB4F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_EEDB4F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8123;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_EEDB4F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_EEDB4F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 23;
               case 1 -> 45;
               case 2 -> 38;
               case 3 -> 63;
               case 4 -> 56;
               case 5 -> 1;
               case 6 -> 21;
               case 7 -> 7;
               case 8 -> 53;
               case 9 -> 46;
               case 10 -> 43;
               case 11 -> 6;
               case 12 -> 50;
               case 13 -> 48;
               case 14 -> 9;
               case 15 -> 13;
               case 16 -> 44;
               case 17 -> 33;
               case 18 -> 17;
               case 19 -> 8;
               case 20 -> 29;
               case 21 -> 57;
               case 22 -> 52;
               case 23 -> 32;
               case 24 -> 49;
               case 25 -> 61;
               case 26 -> 41;
               case 27 -> 39;
               case 28 -> 35;
               case 29 -> 30;
               case 30 -> 58;
               case 31 -> 36;
               case 32 -> 24;
               case 33 -> 31;
               case 34 -> 0;
               case 35 -> 18;
               case 36 -> 14;
               case 37 -> 19;
               case 38 -> 5;
               case 39 -> 22;
               case 40 -> 15;
               case 41 -> 28;
               case 42 -> 26;
               case 43 -> 54;
               case 44 -> 37;
               case 45 -> 3;
               case 46 -> 55;
               case 47 -> 27;
               case 48 -> 4;
               case 49 -> 10;
               case 50 -> 2;
               case 51 -> 40;
               case 52 -> 25;
               case 53 -> 12;
               case 54 -> 62;
               case 55 -> 60;
               case 56 -> 16;
               case 57 -> 59;
               case 58 -> 42;
               case 59 -> 47;
               case 60 -> 34;
               case 61 -> 20;
               case 62 -> 51;
               default -> 11;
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

   private static void a() {
      h[0] = ";\u0005K XK0\nZo%^\"\u0010X,";
      h[1] = "\b~\u0003:)\u001d\u0003q\u0012uT\u0005\u0010v\u001b<";
      h[2] = "!>\u0014AM3=$\u0016\u001dW'-']\fP4+b\u0010\u0000R+/\"\u0017A|)#!\u0012\u0001[\u0013:%\u001f\u001c";
      h[3] = "\b\u0015D\"\u001a\u0000\u0003\u001aUm{\u000e\b\u0011Q7";
      h[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      h[5] = "\\\u0004\u001cn\r\u0001@\u001e\u001e2\u0017\u0015P\u001dU#\u0013\u001dV\u0018\u000fn\u001e\u0004ZX\u001d%\u001e\u0000F\u0004\u001en\u001c\u001b^\u001b\u001a.\u001bZR\u0004\u001cn:\u001aP\u001e\u001a.\u000b&V\u0010\u001e2\u001a\u001aP\u0013";
      h[6] = "k\u000eX){\u0016d\u001b\u0000\u00054\u0014g\u0000\\%0\u001cT=b\r-\u001bd\u001fZ!:\u0016";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "\u0017\u0016R@6\n\u000b\fP\u001c,\u001e\u001b\u000f\u001b\r(\u0016\u001d\nA@-\u0012\b\b\u001bϦ";
      h[9] = int.class;
      i[9] = "java/lang/Integer";
      h[10] = "3JY;\u007f-/P[ge9?S\u0010vb*9\u0016Rzj?5VY;A7;_[g";
      h[11] = "B:rc>^^ p?$JN#;. BH&ac%F]$;ĵ";
      h[12] = "S1(\u001e\u007f\u001dM92Q\u0019\tJ8\u0013\u001e!";
      h[13] = "'Y\u001b\\0M;C\u0019\u0000*Y+@R\u0011.Q-E\b\\Н";
      h[14] = "NzX}\")EuI2X-VtY}n)A";
      h[15] = char.class;
      i[15] = "java/lang/Character";
      h[16] = "\u001bw\n\u0004\u0002n\u001e8:\f@b";
      h[17] = "\u00054\u000b'D'\u001b<\u0011h\u0010;\u001f{'/\u001a\u0017\u0001!\u000f?";
      h[18] = "?Kq|d_!Ck3 K'\u0004M|8l<Fb";
      h[19] = ";\r\u0015C1/>B*Lo3%?\u0017Pz'<";
      h[20] = "Q\f";
      h[21] = "\rj?,p/\u0011p=pj;\u0001svam(\u000764me=\u000bv?,K\u0016\r\u007f";
      h[22] = "\u00189|uOsm\u0019wz^<\f\u0017|qZfx";
      h[23] = "ZjW0*_DbM\u007fADEfD#e^YdO";
      h[24] = "=25\u0017s\n6=$X\u001e\u000e6!\u0010\u0013,\u00132= \u0013";
      h[25] = "_8*=;_T7;rV_T*/";
      h[26] = "h\u0012\u0005#R\b\u001d2\u000e,CGp2\u000e1WR";
      h[27] = "`S#LV^k\\2\u0003\nWl^0N\f\u001cI];^\f@\u007fQ!B\n";
      h[28] = "(OtR_\u0004]o\u007f]NK<atVJ\u0011H";
      h[29] = "Bv";
      h[30] = "DX*'x6\u001e\u0019m)\u0016гy\u001aj&t(H^o uJ";
      h[31] = "o\u007f-UU\u0004gp-^:\u000e;l$[Q\u0019V}2\u0002K\u0011:.{\f@t?fpC_\u0018l/~H:M=y']JE2y,2";
      h[32] = ")\u000bQ+E\u0015)\u0004Z8%\u0007.\u0011m?@\u0005CT@;B\u00073\\O;Ih";
      h[33] = "\u001aV5D\u0016\u0018TB4GjICRm9SCH[eI[LHP\n\u0005\u0014WF\u0002zY\u000fO[<";
      h[34] = "\"E\u0018\u000b\u00197%R\u0018\u0007r\u0004\u001d\u0010\n\n\u0015-e\u0010\u001bZ\u0018";
      h[35] = "$!J:Sl6sC7>:\"0`b[8OuMfY:?}BfRU";
      h[36] = "\b1\u0012\"O:\u001ac\u001b/\"b\u0018\u0010\u001fiOh\u001f;\u0004b\"8\u000e \u0014,M;Y`\u0007\u0013";
      h[37] = "{;Z\u0005@Z gB\u0007.ԑJeJJSAz+^KP";
      h[38] = "H1%}C%Zg*<,v@l4l,!Zt,?\\}Al1\u0001";
      h[39] = "v&Jss\u0014~)Jx\u001c\u001f2'\\hf\u0005)\"'*f\u0000-/\u0016nc\u0006,M\u0019nx\u0006-|]k~\u0007OtLy{\u000b?|Cypd";
      h[40] = "Va\u0017p@0\f P~.ϓk#WqL.ZgRwML";
      h[41] = "f5\u0001Xqbjl[A\u0014fgl\topx@t\u0019Ko\u001cin[\u001dlae{\u001aZ\u0014";
      h[42] = "./\u001a)\u001cg!)_j\u007f>\"+\"0\u0004$&2\b;\u007f;v.\t3\u0003h0oYVEe7(\u0006&\u0002e%-c";
      h[43] = "\u0019F$@z|W\u00042\u0004\u0015\"%F=\u0014raUN2\u0014y\u000e\u001c\u0014;\u001ez~\u0014\u001b;\u0015\u0015";
      h[44] = "?\u0018\n\u0016\u001cb`\u0017_\u0005dyy\u0012W\u0000?}j\u0018R \u001ehh\u001e1@\u001a~`MA\u001c\u0001f}s";
      h[45] = "8WcJB#'\u0014dW{+/_fW{\u007f>HfB\u000bw1Hm-\u0018\u007f/OdQK9n\u001f\u0001\u0011\u000596\u001bqM\u001e!+%";
      h[46] = "LI\u000eW\rk\u0011[\roSySxH\bDyU\\Co\u0005\u007fBG]\u001f\rpBL2VWyHOB^XyC \u000b\u0004Qs@P\u0003\u000bQx/";
      h[47] = "G}L\u00177\u0016K$\u0016\u000eR\u0003O*S\u0004RTU2KW\"\bN*Vi";
      h[48] = "Vsg92yQdg5Yȃi&u8>c\u0011&dh3";
      h[49] = "\tt$\u001b\u0016h\tet\u0016m\u007fThKFPhEq;\u0001Pz@\u0014qA\u0015l\\d6A\u0007i9";
      h[50] = "7P\u001b\u0015\u0014H%\u0006\u0014T{\u001d=\u0016\u000b\b\u0016\u000b[\u0005\u0012\u0010\u001c\u001f2[AV\u000bp";
      h[51] = "fHgn\u0001m/\b> `-_\b4q\u0007n/\u0000;q\f\u0001fZ2{\u000fqnU2p`";
      h[52] = "\u007fs.k\r\u0012xd.gf\u0017'\u007f0N\u0002\u001a;m\\<\r\u001e'y,4\u0002\u001e,\u0016==\\\u0010%d`f\u001e\u0011@";
      h[53] = "<W{R\u001d\u0012;@{^v\u001fn\\hZ\u001b8g[rGvJh_nS\u0006Bg_e<\u0015\u0018=\tqA\u0019\r|N\t\u0002\f\u0017aP8F\t\u0011`27F\u0012\u0011a\u0003sC\u0014\u0010\u0003S1\u0006\u0015\u0016q\u000ejD\u0014s";
      h[54] = "|\u0011\u0001\u0001C't\u001e\u0001\n,:<\u0007\u0005\u0002WW\u007fG\u0014\u001aI'8G\u0006\u001f,l(\u0006\u0006YCo\u007fF\u0015f";
      h[55] = ":n\u000ehb/`/If\fȠ\u0007+_`k<w#P``S";
      h[56] = "X,\u001b!n\u000bX=K,\u0015\u0018\u000f*\b/t\u0015\u0013\u000f\u00197\u0015IU4\b#e\u000eU&\rF.\u001e\u0014&K)-IT5t";
      h[57] = "\u0002:\u0010\u0012\u000b\u0016\n5\u0010\u0019d\u0002V7\u0012\t\u0004f\u0005+\u0019\u0017\u0006WA.\u001f\u0016d";
      h[58] = "v\u0012A}\u001a\f+I\u0003|\u007f\u0011zV7s\u0014\u001a~P\u0016r4\u0019qQ\u0007d\u0002\u0015kM\u0001\u001e\u001e\u0012kH\u001d~\u0010BgI{\u007f\u0004\u0007hIDp\u0002B+*";
      h[59] = "Qo\u0018\u0013qqVx\u0018\u001f\u001ațn6\u0014\u0002y.\u001ej\u000f\u001ad\u0010";
      h[60] = "xC[\u0011!D\u007fT[\u001dJLGO\u0013\u0015q\u001e#FVCv%.\u001cCDqA'Y\u0015CJ";
      h[61] = "}$(C!+u+(HN0#)9M/=?O*Z/ '\u007f:\u001fw9Dt(X$d+w\u007f\u00187[";
      h[62] = "n~Tw\u0018D|([6w\u0013o8\u007fm\u000f\u0001~\u001fBq\u001a\u0015gDUf\u001bMo}G4\u0012@\u0002(\u000eo\t\u0019|$W5\u0010|";
      h[63] = "sD\u0006k\u0004etS\u0006goөL\u001a\u0019y\u0005;#\u0019N9\u0016";
      h[64] = ";\u000eFC\u0019ge]\u0000Tvh9\u001dCi\u0012c1\u0000YXv4i\u0015CA\u0006si\u0007F$";
      h[65] = ">\u0002wd+O7G!c\u0010B;TF\"hS-Uf$}GWQ'5+\u00103Xbc,+kFb<.[7]z!\u0010";
      h[66] = "4CH2@,3TH>+Ż\u000bL\\&V-vLS-E";
      h[67] = "m\u000e~\u0006\u0002\u00143]8\u0011m\u001dk\u0016B\u0006\u0017\u0010O\tj\u0004\u0000\u001b~\u0016\u0007Z\u0000\u0001hRhYWA{m";
      h[68] = "p\u0010'G\u001e0p\u0001wJe0=\fH\u001aX0<\u00158]X\"9pr\u001d\u001d4%\u00005\u001d\u000f1@JuX\u0019-0\ruJ\u001cH";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(219249080754038L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(219249080754038L, 0L);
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
               var23 = b(219249080754038L, 0L);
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
         if (var8 != 250 && var8 != 219 && var8 != 210 && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_EEDB4F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
