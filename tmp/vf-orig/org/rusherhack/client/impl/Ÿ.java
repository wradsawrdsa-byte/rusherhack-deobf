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
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.local.LocalAccess;

public final class Ÿ extends URLClassLoader {
   private final HashMap<String, byte[]> ȓ;
   private final File ľ;
   private static final boolean ӥ;
   private final HashMap<String, byte[]> Z;
   private static final long a = yd.a(5746426112009406905L, 5064615799713962954L, MethodHandles.lookup().lookupClass()).a(186083259619774L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[69];
   private static final String[] i = new String[69];

   public IPlugin ă(Έ var1) {
      long var2 = a ^ 95058619499089L;
      Έ var4 = var1;
      Ÿ var6 = this;
      String var5 = c<"M">(var4, 5311864824093904607L, var2);
      Class var7 = c<"M">(var6, db.a(var5), 5311828356217390364L, var2);
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      Class[] var9 = new Class[var10001];
      var10003 = true;
      Constructor var8 = c<"M">(var7, var9, 5311109214390389939L, var2);
      var10001 = 2 & 5;
      var10003 = true;
      Object[] var11 = new Object[var10001];
      var10003 = true;
      return (IPlugin)c<"M">(var8, var11, 5309958285317459288L, var2);
   }

   public Ÿ(File var1) {
      long var2 = a ^ 59500976021331L;
      File var4 = var1;
      Ÿ var5 = this;
      String var10001 = a<"t">(8500, 2015546414308569147L ^ var2) + var4.getName();
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      URL[] var6 = new URL[var10002];
      var10004 = true;
      var5./* $VF: Unable to resugar constructor */<init>(var10001, var6, org.rusherhack.client.џ.class.getClassLoader());
      var5.ȓ = new HashMap<>();
      var5.Z = new HashMap<>();
      var5.ľ = var4;
      c<"M">(var5, -3119046437683651942L, var2);
   }

   private void ȃ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Ÿ.a J
      // 003: ldc2_w 121399718887405
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 8362191837594076805
      // 00b: lload 1
      // 00c: invokedynamic ì (JJ)I bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: astore 6
      // 015: new java/util/jar/JarFile
      // 018: dup
      // 019: aload 6
      // 01b: ldc2_w 8365099758343330170
      // 01e: lload 1
      // 01f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: invokespecial java/util/jar/JarFile.<init> (Ljava/io/File;)V
      // 027: astore 7
      // 029: aload 7
      // 02b: ldc2_w 8361767654316192150
      // 02e: lload 1
      // 02f: invokedynamic M (Ljava/lang/Object;JJ)Ljava/util/Enumeration; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 5
      // 036: aload 5
      // 038: ldc2_w 8365014959731443855
      // 03b: lload 1
      // 03c: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ifeq 23b
      // 044: iload 3
      // 045: ifne 246
      // 048: goto 055
      // 04b: ldc2_w 8361345072266205378
      // 04e: lload 1
      // 04f: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 5
      // 057: ldc2_w 8364961798097920562
      // 05a: lload 1
      // 05b: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: checkcast java/util/zip/ZipEntry
      // 063: dup
      // 064: astore 0
      // 065: ldc2_w 8363004778138164912
      // 068: lload 1
      // 069: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ifeq 080
      // 071: aload 5
      // 073: goto 038
      // 076: ldc2_w 8361345072266205378
      // 079: lload 1
      // 07a: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 7
      // 082: aload 0
      // 083: ldc2_w 8361435257266239753
      // 086: lload 1
      // 087: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: astore 4
      // 08e: aload 4
      // 090: ldc2_w 8362090931124803259
      // 093: lload 1
      // 094: invokedynamic M (Ljava/lang/Object;JJ)[B bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: astore 8
      // 09b: aload 0
      // 09c: ldc2_w 8362780065298107550
      // 09f: lload 1
      // 0a0: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: iload 3
      // 0a6: ifne 17e
      // 0a9: sipush 2450
      // 0ac: ldc2_w 3265909698928359466
      // 0af: lload 1
      // 0b0: lxor
      // 0b1: invokedynamic t (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w 8361685400583202625
      // 0b9: lload 1
      // 0ba: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 8361262806981953793
      // 0c2: lload 1
      // 0c3: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ifeq 15e
      // 0cb: goto 0d8
      // 0ce: ldc2_w 8361345072266205378
      // 0d1: lload 1
      // 0d2: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: ldc2_w 8362780065298107550
      // 0dc: lload 1
      // 0dd: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: bipush 2
      // 0e3: bipush 5
      // 0e4: iand
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: aload 0
      // 0e9: ldc2_w 8362780065298107550
      // 0ec: lload 1
      // 0ed: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w 8361000981200358137
      // 0f5: lload 1
      // 0f6: invokedynamic M (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: sipush 17340
      // 0fe: ldc2_w 8960126928469338115
      // 101: lload 1
      // 102: lxor
      // 103: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Ÿ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: isub
      // 10c: ldc2_w 8363078612669295376
      // 10f: lload 1
      // 110: invokedynamic M (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: sipush 399
      // 118: ldc2_w 8455441193587337778
      // 11b: lload 1
      // 11c: lxor
      // 11d: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Ÿ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: sipush 28815
      // 128: ldc2_w 8321403803332090675
      // 12b: lload 1
      // 12c: lxor
      // 12d: invokedynamic t (IJ)I bsm=org/rusherhack/client/impl/Ÿ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: ldc2_w 8359146577206743443
      // 138: lload 1
      // 139: invokedynamic M (Ljava/lang/Object;CCJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: astore 9
      // 140: aload 4
      // 142: aload 6
      // 144: ldc2_w 8361571127755290052
      // 147: lload 1
      // 148: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 9
      // 14f: aload 8
      // 151: ldc2_w 8365259993369589869
      // 154: lload 1
      // 155: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: pop
      // 15b: goto 181
      // 15e: aload 6
      // 160: ldc2_w 8362878179230137458
      // 163: lload 1
      // 164: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 0
      // 16a: ldc2_w 8362780065298107550
      // 16d: lload 1
      // 16e: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: aload 8
      // 175: ldc2_w 8365259993369589869
      // 178: lload 1
      // 179: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: pop
      // 17f: aload 4
      // 181: ifnull 036
      // 184: aload 4
      // 186: ldc2_w 8362539104356342626
      // 189: lload 1
      // 18a: invokedynamic M (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: goto 036
      // 192: astore 8
      // 194: aload 4
      // 196: iload 3
      // 197: ifne 1ac
      // 19a: ifnull 1ca
      // 19d: goto 1aa
      // 1a0: ldc2_w 8361345072266205378
      // 1a3: lload 1
      // 1a4: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: aload 4
      // 1ac: ldc2_w 8362539104356342626
      // 1af: lload 1
      // 1b0: invokedynamic M (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: aload 8
      // 1b7: iload 3
      // 1b8: ifeq 1cc
      // 1bb: astore 9
      // 1bd: aload 8
      // 1bf: aload 9
      // 1c1: ldc2_w 8364887582852783451
      // 1c4: lload 1
      // 1c5: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: aload 8
      // 1cc: athrow
      // 1cd: astore 4
      // 1cf: ldc2_w 8362924775639533044
      // 1d2: lload 1
      // 1d3: invokedynamic Ò (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: sipush 21787
      // 1db: ldc2_w 8869056478748861606
      // 1de: lload 1
      // 1df: lxor
      // 1e0: invokedynamic t (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ldc2_w 8362232901028714422
      // 1e8: lload 1
      // 1e9: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: bipush 3
      // 1ef: bipush 1
      // 1f0: dup
      // 1f1: pop2
      // 1f2: anewarray 66
      // 1f5: bipush 1
      // 1f6: dup
      // 1f7: pop2
      // 1f8: dup
      // 1f9: bipush 5
      // 1fa: bipush 3
      // 1fb: ishr
      // 1fc: bipush 1
      // 1fd: dup
      // 1fe: pop2
      // 1ff: aload 0
      // 200: ldc2_w 8362780065298107550
      // 203: lload 1
      // 204: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: aastore
      // 20a: dup
      // 20b: bipush 2
      // 20c: bipush 3
      // 20d: ixor
      // 20e: dup
      // 20f: dup
      // 210: pop2
      // 211: aload 6
      // 213: ldc2_w 8365099758343330170
      // 216: lload 1
      // 217: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w 8362700550328048532
      // 21f: lload 1
      // 220: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: aastore
      // 226: dup
      // 227: bipush 2
      // 228: bipush 1
      // 229: dup
      // 22a: pop2
      // 22b: aload 4
      // 22d: aastore
      // 22e: ldc2_w 8362349101426294772
      // 231: lload 1
      // 232: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: iload 3
      // 238: ifeq 036
      // 23b: aload 7
      // 23d: ldc2_w 8363138223331241378
      // 240: lload 1
      // 241: invokedynamic M (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: return
      // 247: astore 5
      // 249: aload 7
      // 24b: ldc2_w 8363138223331241378
      // 24e: lload 1
      // 24f: invokedynamic M (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 5
      // 256: iload 3
      // 257: ifeq 268
      // 25a: astore 0
      // 25b: aload 5
      // 25d: dup
      // 25e: aload 0
      // 25f: ldc2_w 8364887582852783451
      // 262: lload 1
      // 263: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: athrow
      // 269: astore 7
      // 26b: ldc2_w 8362924775639533044
      // 26e: lload 1
      // 26f: invokedynamic Ò (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: sipush 22442
      // 277: ldc2_w 292421419565835800
      // 27a: lload 1
      // 27b: lxor
      // 27c: invokedynamic t (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w 8361685400583202625
      // 284: lload 1
      // 285: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: bipush 2
      // 28b: bipush 1
      // 28c: dup
      // 28d: pop2
      // 28e: anewarray 66
      // 291: bipush 1
      // 292: dup
      // 293: pop2
      // 294: dup
      // 295: bipush 3
      // 296: bipush 2
      // 297: ishr
      // 298: bipush 1
      // 299: dup
      // 29a: pop2
      // 29b: aload 6
      // 29d: ldc2_w 8365099758343330170
      // 2a0: lload 1
      // 2a1: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w 8362700550328048532
      // 2a9: lload 1
      // 2aa: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aastore
      // 2b0: dup
      // 2b1: bipush 3
      // 2b2: bipush 5
      // 2b3: iand
      // 2b4: dup
      // 2b5: dup
      // 2b6: pop2
      // 2b7: aload 7
      // 2b9: aastore
      // 2ba: ldc2_w 8362349101426294772
      // 2bd: lload 1
      // 2be: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: return
      // try (63 -> 81): 82 java/lang/Throwable
      // try (42 -> 48): 48 java/lang/Throwable
      // try (24 -> 30): 31 java/lang/Throwable
      // try (58 -> 147): 167 java/lang/Throwable
      // try (147 -> 160): 167 java/lang/Throwable
      // try (177 -> 181): 184 java/lang/Throwable
      // try (52 -> 147): 192 java/lang/Throwable
      // try (168 -> 172): 173 java/lang/Throwable
      // try (147 -> 192): 192 java/lang/Throwable
      // try (18 -> 52): 256 java/lang/Throwable
      // try (52 -> 147): 256 java/lang/Throwable
      // try (147 -> 192): 256 java/lang/Throwable
      // try (192 -> 251): 256 java/lang/Throwable
      // try (257 -> 261): 264 java/lang/Throwable
      // try (10 -> 52): 272 java/lang/Exception
      // try (52 -> 147): 272 java/lang/Exception
      // try (147 -> 192): 272 java/lang/Exception
      // try (192 -> 272): 272 java/lang/Exception
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      long var2 = a ^ 12458858406654L;
      String var5 = var1;
      Ÿ var6 = this;

      try {
         if (c<"Ò">(-6261429030180057086L, var2)) {
            c<"M">(c<"Ò">(-6260998561383311129L, var2), a<"t">(25811, 5184449503128029299L ^ var2) + var5, -6260750086287257436L, var2);
         }
      } catch (class_151 var4) {
         throw c<"ì">(var4, -6261672301752154671L, var2);
      }

      return var6.getResourceAsStream(var5);
   }

   static {
      _clinit_done: {
      long var20 = a ^ 106745921972942L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[13];
      int var16 = 0;
      String var15 = "®\u009eo¶;ûî9\u0018ì¾ö\u009fÜgS\u009b¦p½\u0018\u0000ý\u0080(Ï\u0084²Åó\u0013q(¬ h\u000eÇdDêÆ\u0095\u008aÊn\b¬\u0010¶.@æ\u0087U\u0092î\u0017¼>.PSIiHw5ÁöýÊdõ½Þ | \u0088\u0082ßg¾G»L®\u0093n\r\u009c9ÁW$\th\u0005\u0099\u0016\u0084.\\÷\u0016TÈ\u001d>\u001d]ø\thÐhP £b\u008c\u0097\\\u001eÀs\u009dmF¬ïÚMÂuµD\u0010n?ydº¢¨9åû9S\u000f\u0014\"ô@\u001aJÔX)VNâ¨\u0004hÂ+ã\u001f1öEKü\u0097K\u001c\u0000¦\u008e2¡ÇØ÷!ìj\u0098\u009ed\u000e\u0086ð\u0012Òçj\u0014É\u000bF¤²^\u008a\u008a\u0012¥%EóÉIÊ\u0084x\u0081\u0010¹¢ZÚÅõo¦ª<»¼\"c\u001f\u0018(²}©ªDö Una¡\u0016\u001b$\rvHïrÈ£F\u0095\u0004Þ1çÕô.çalY:'n=x\u00128Ðw:@QR¦Ó+{\u0005qTÇ\u000b\u0011nTû©ÞÉï¬tª¦\u0080Ë¦2C®Óö.Ûõ\u0003C\u0093¶£\u0017#.§Ó\u0004\u000e¦\u0089í\u0011\u00adf(\u007fµL\b\"\u0098\u0001<|U\u008a7I\u009fG¤\u009f\u009bQÎù8zSX.\u009dOÐ¬.\u0011\u0087¬\u0007\u009b$cùu8\u007f\n\bÔw\u0004¾ÃË\u0083d\u008e±mc\"?M¥çe\u0017\u0083Æ\u0002\u0092-¡·\t2ÀâÚZx^îcEy\u0012µÜ}M\u0085\tÁ*Èª\u008f²ã%@_F÷3Ô\u0081u=û¿Ñ¬!8D\u0018¢\u0097Ã$Qì\fñ\u001fþñjVÒsý«±ËÌ\rï±5(¼\u009e\u0002u²íÈ\u0090}\u0091sE_i¦ùÐïï\u001cÛÂó";
      int var17 = "®\u009eo¶;ûî9\u0018ì¾ö\u009fÜgS\u009b¦p½\u0018\u0000ý\u0080(Ï\u0084²Åó\u0013q(¬ h\u000eÇdDêÆ\u0095\u008aÊn\b¬\u0010¶.@æ\u0087U\u0092î\u0017¼>.PSIiHw5ÁöýÊdõ½Þ | \u0088\u0082ßg¾G»L®\u0093n\r\u009c9ÁW$\th\u0005\u0099\u0016\u0084.\\÷\u0016TÈ\u001d>\u001d]ø\thÐhP £b\u008c\u0097\\\u001eÀs\u009dmF¬ïÚMÂuµD\u0010n?ydº¢¨9åû9S\u000f\u0014\"ô@\u001aJÔX)VNâ¨\u0004hÂ+ã\u001f1öEKü\u0097K\u001c\u0000¦\u008e2¡ÇØ÷!ìj\u0098\u009ed\u000e\u0086ð\u0012Òçj\u0014É\u000bF¤²^\u008a\u008a\u0012¥%EóÉIÊ\u0084x\u0081\u0010¹¢ZÚÅõo¦ª<»¼\"c\u001f\u0018(²}©ªDö Una¡\u0016\u001b$\rvHïrÈ£F\u0095\u0004Þ1çÕô.çalY:'n=x\u00128Ðw:@QR¦Ó+{\u0005qTÇ\u000b\u0011nTû©ÞÉï¬tª¦\u0080Ë¦2C®Óö.Ûõ\u0003C\u0093¶£\u0017#.§Ó\u0004\u000e¦\u0089í\u0011\u00adf(\u007fµL\b\"\u0098\u0001<|U\u008a7I\u009fG¤\u009f\u009bQÎù8zSX.\u009dOÐ¬.\u0011\u0087¬\u0007\u009b$cùu8\u007f\n\bÔw\u0004¾ÃË\u0083d\u008e±mc\"?M¥çe\u0017\u0083Æ\u0002\u0092-¡·\t2ÀâÚZx^îcEy\u0012µÜ}M\u0085\tÁ*Èª\u008f²ã%@_F÷3Ô\u0081u=û¿Ñ¬!8D\u0018¢\u0097Ã$Qì\fñ\u001fþñjVÒsý«±ËÌ\rï±5(¼\u009e\u0002u²íÈ\u0090}\u0091sE_i¦ùÐïï\u001cÛÂó".length();
      int var14 = 48;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new String[13];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "Òc\u0088\u0001i²¨\u0011þ¶\f\u009a\u009aÄY\f\u0010-Kìçbñ2";
                     int var5 = "Òc\u0088\u0001i²¨\u0011þ¶\f\u009a\u009aÄY\f\u0010-Kìçbñ2".length();
                     int var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
                        int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
                        long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
                        int var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[3];
                     ӥ = c<"M">(c<"ì">(c<"ì">(a<"t">(23696, 4142652074858117132L ^ var20), 7001307338095784546L, var20), c<"ì">(a<"t">(18028, 6460165516953641715L ^ var20), 7002976442358858389L, var20), 7002792760967233551L, var20), c<"ì">(a<"t">(30946, 7141652351509814395L ^ var20), 7001307338095784546L, var20), 7001082393762548784L, var20);
                     break _clinit_done;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "dX¬\u0016ÄUÇ\u0086»hÅ²\u009dÙÒ\u0004^\u001a\u0002«D\u009a;#I±ð'n¯\u0006z\u0010\u008aÍ\u009fcQcä\u001cË\u0014ì\u0088ÍH\u0082\u0011)õfM§dÂÞ\u008aq\u0097\u009d\u0003\tr81lë\u0090±\u0019\u009a.\u0081M¯¤\u0004|/laE×¼\u000e[\u000eú\"UÖª[ \u00ad>ðà)íp\u0083\u000bÃXB¹\u0096ìl\u0095åXÞ4Ð`õe¸";
                  var17 = "dX¬\u0016ÄUÇ\u0086»hÅ²\u009dÙÒ\u0004^\u001a\u0002«D\u009a;#I±ð'n¯\u0006z\u0010\u008aÍ\u009fcQcä\u001cË\u0014ì\u0088ÍH\u0082\u0011)õfM§dÂÞ\u008aq\u0097\u009d\u0003\tr81lë\u0090±\u0019\u009a.\u0081M¯¤\u0004|/laE×¼\u000e[\u000eú\"UÖª[ \u00ad>ðà)íp\u0083\u000bÃXB¹\u0096ìl\u0095åXÞ4Ð`õe¸".length();
                  var14 = 64;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
      }
   }

   @Override
   public URL findResource(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Ÿ.a J
      // 03: ldc2_w 115819433177269
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -335021517263267143
      // 0b: lload 2
      // 0c: invokedynamic ì (JJ)I bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -337332941276003767
      // 1a: lload 2
      // 1b: invokedynamic Ò (JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: iload 4
      // 22: ifeq 8e
      // 25: ifeq 68
      // 28: goto 35
      // 2b: ldc2_w -337365123069814886
      // 2e: lload 2
      // 2f: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: ldc2_w -335776585045226836
      // 38: lload 2
      // 39: invokedynamic Ò (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: aload 0
      // 3f: sipush 18556
      // 42: ldc2_w 2123644262391805599
      // 45: lload 2
      // 46: lxor
      // 47: invokedynamic t (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: swap
      // 4d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 52: ldc2_w -336016297267412241
      // 55: lload 2
      // 56: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: goto 68
      // 5e: ldc2_w -337365123069814886
      // 61: lload 2
      // 62: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 1
      // 69: iload 4
      // 6b: ifeq d8
      // 6e: ldc2_w -335819049599356118
      // 71: lload 2
      // 72: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 0
      // 78: ldc2_w -337654879899475378
      // 7b: lload 2
      // 7c: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: goto 8e
      // 84: ldc2_w -337365123069814886
      // 87: lload 2
      // 88: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: ifeq d7
      // 91: new java/net/URL
      // 94: dup
      // 95: sipush 25379
      // 98: ldc2_w 6013234049811471822
      // 9b: lload 2
      // 9c: lxor
      // 9d: invokedynamic t (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ldc2_w -336475041664067346
      // a5: lload 2
      // a6: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: aconst_null
      // ac: bipush -1
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: new org/rusherhack/client/impl/Ξ
      // b3: aload 0
      // b4: dup_x1
      // b5: dup
      // b6: pop2
      // b7: dup
      // b8: aload 1
      // b9: invokespecial org/rusherhack/client/impl/Ξ.<init> (Lorg/rusherhack/client/impl/Ÿ;)V
      // bc: invokespecial java/net/URL.<init> (Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/net/URLStreamHandler;)V
      // bf: areturn
      // c0: ldc2_w -337365123069814886
      // c3: lload 2
      // c4: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: astore 5
      // cc: aload 5
      // ce: ldc2_w -336255831412971233
      // d1: lload 2
      // d2: invokedynamic M (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: aload 1
      // d8: aload 0
      // d9: invokespecial java/net/URLClassLoader.findResource (Ljava/lang/String;)Ljava/net/URL;
      // dc: areturn
      // try (42 -> 52): 53 java/net/MalformedURLException
      // try (17 -> 37): 38 java/net/MalformedURLException
      // try (12 -> 18): 19 java/net/MalformedURLException
      // try (58 -> 82): 87 java/net/MalformedURLException
      // try (57 -> 83): 83 net/minecraft/class_151
   }

   @Nullable
   @Override
   public URL getResource(String var1) {
      long var2 = a ^ 97342781904145L;
      String var5 = var1;
      Ÿ var6 = this;

      try {
         if (c<"Ò">(2230896603428235245L, var2)) {
            c<"M">(c<"Ò">(2230167092693282568L, var2), a<"t">(22391, 7566587568268348466L ^ var2) + var5, 2229857045004265291L, var2);
         }
      } catch (class_151 var4) {
         throw c<"ì">(var4, 2230761668241175102L, var2);
      }

      return var6.getResource(var5);
   }

   @Override
   public Class<?> loadClass(String var1) {
      long var2 = a ^ 139341397779307L;
      String var5 = var1;
      Ÿ var6 = this;

      try {
         if (c<"Ò">(-6300647382306745961L, var2)) {
            c<"M">(c<"Ò">(-6302502813879232142L, var2), a<"t">(8852, 5964888208350433196L ^ var2) + var5, -6302738090556780239L, var2);
         }
      } catch (class_151 var4) {
         throw c<"ì">(var4, -6300703169320516540L, var2);
      }

      int var10002 = 3 >> 2;
      boolean var10004 = true;
      return var6.loadClass(db.a(var5), (var10002 != 0));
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
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Ÿ.a J
      // 03: ldc2_w 23743296892292
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2767672501818607496
      // 0b: lload 2
      // 0c: invokedynamic ì (JJ)I bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 2765475927992180600
      // 1a: lload 2
      // 1b: invokedynamic Ò (JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: iload 4
      // 22: ifeq 8e
      // 25: ifeq 68
      // 28: goto 35
      // 2b: ldc2_w 2765224444543339179
      // 2e: lload 2
      // 2f: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: ldc2_w 2767013610501085085
      // 38: lload 2
      // 39: invokedynamic Ò (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: aload 0
      // 3f: sipush 14439
      // 42: ldc2_w 1687575547260361662
      // 45: lload 2
      // 46: lxor
      // 47: invokedynamic t (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Ÿ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: swap
      // 4d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 52: ldc2_w 2767257716337975262
      // 55: lload 2
      // 56: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: goto 68
      // 5e: ldc2_w 2765224444543339179
      // 61: lload 2
      // 62: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 1
      // 69: iload 4
      // 6b: ifeq c1
      // 6e: ldc2_w 2766124218022913965
      // 71: lload 2
      // 72: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 0
      // 78: ldc2_w 2765514059469094783
      // 7b: lload 2
      // 7c: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: goto 8e
      // 84: ldc2_w 2765224444543339179
      // 87: lload 2
      // 88: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: ifeq c0
      // 91: aload 1
      // 92: ldc2_w 2766124218022913965
      // 95: lload 2
      // 96: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: aload 0
      // 9c: ldc2_w 2766157660557174618
      // 9f: lload 2
      // a0: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: checkcast [B
      // a8: astore 5
      // aa: aload 1
      // ab: aload 0
      // ac: bipush 3
      // ad: bipush 3
      // ae: ixor
      // af: bipush 1
      // b0: dup
      // b1: pop2
      // b2: aload 5
      // b4: dup_x1
      // b5: arraylength
      // b6: ldc2_w 2765907822369351798
      // b9: lload 2
      // ba: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)Ljava/lang/Class; bsm=org/rusherhack/client/impl/Ÿ.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: areturn
      // c0: aload 1
      // c1: aload 0
      // c2: invokespecial java/net/URLClassLoader.findClass (Ljava/lang/String;)Ljava/lang/Class;
      // c5: areturn
      // try (12 -> 18): 19 net/minecraft/class_151
      // try (17 -> 37): 38 net/minecraft/class_151
      // try (42 -> 52): 53 net/minecraft/class_151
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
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
            throw new RuntimeException("org/rusherhack/client/impl/Ÿ", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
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
         throw new RuntimeException("org/rusherhack/client/impl/Ÿ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8123;
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])g.get(var8);

         int var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = (int)var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Ÿ", var14);
         }

         int var15 = (((Object[])var10)[4] & 0xFF) << 24
            | (((Object[])var10)[5] & 0xFF) << 16
            | (((Object[])var10)[6] & 0xFF) << 8
            | ((Object[])var10)[7] & 0xFF;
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
         throw new RuntimeException("org/rusherhack/client/impl/Ÿ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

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
      }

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

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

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
      }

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

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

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

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 250 && var8 != 219 && var8 != 210 && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 77) {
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

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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
         throw new RuntimeException("org/rusherhack/client/impl/Ÿ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
