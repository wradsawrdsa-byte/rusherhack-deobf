package org.rusherhack.core.logging.output;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class FileOutput implements ILog {
   public static final SimpleDateFormat DATE_FORMAT;
   private File ӱ;
   private static String Č;
   private static final long b = C_D10D50.a(-6249645979407757950L, 6498023657364168764L, MethodHandles.lookup().lookupClass()).a(47951901852066L);
   private static final String[] d;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long j;
   private static final Object[] k = new Object[55];
   private static final String[] l = new String[55];

   public FileOutput(Path var1) {
      long var2 = b ^ 119820839995654L;
      super();
      long var10004 = 1023975916205886800L;
      this.ӱ = null;
      long var10002 = 1024654762619370587L;
      this.Ѷ(var1);
   }

   @Override
   public void debug(String var1) {
      long var2 = b ^ 26199212354428L;
      short var10001 = 17099;
      long var10002 = 314008733882061257L ^ var2;
      var10002 = 3192748880480142271L;
      String var6 = C_B3684F.ȭ("[U]EX");
      long var10003 = 3189625328502980323L;
      this.ɵ(var6, var1);
   }

   @Override
   public void error(String var1) {
      long var2 = b ^ 57981130388830L;
      short var10001 = 30790;
      long var10002 = 4575694871472469358L ^ var2;
      var10002 = -978819302916350063L;
      String var6 = Notification.$("ERROR");
      long var10003 = -981239092797579071L;
      this.ɵ(var6, var1);
   }

   private void ɵ(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/logging/output/FileOutput.b J
      // 003: ldc2_w 108033652293161
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4113091534137391145
      // 00b: lload 3
      // 00c: invokedynamic M (JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 4114858580470725247
      // 01b: lload 3
      // 01c: invokedynamic H (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 5
      // 023: ifnonnull 053
      // 026: ifnonnull 037
      // 029: goto 036
      // 02c: ldc2_w 4113597025412584988
      // 02f: lload 3
      // 030: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: return
      // 037: aload 1
      // 038: aload 5
      // 03a: ifnonnull 06d
      // 03d: ldc2_w 4114858580470725247
      // 040: lload 3
      // 041: invokedynamic H (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: goto 053
      // 049: ldc2_w 4113597025412584988
      // 04c: lload 3
      // 04d: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: ldc2_w 4114772105480016884
      // 056: lload 3
      // 057: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ifne 092
      // 05f: aload 1
      // 060: goto 06d
      // 063: ldc2_w 4113597025412584988
      // 066: lload 3
      // 067: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: dup
      // 06e: ldc2_w 4114858580470725247
      // 071: lload 3
      // 072: invokedynamic H (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 4114097730713489691
      // 07a: lload 3
      // 07b: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w 4114711078136155943
      // 083: lload 3
      // 084: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w 4113827890405821300
      // 08c: lload 3
      // 08d: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: aload 0
      // 093: aload 5
      // 095: ifnonnull 0a9
      // 098: ifnull 10f
      // 09b: goto 0a8
      // 09e: ldc2_w 4113597025412584988
      // 0a1: lload 3
      // 0a2: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: aload 5
      // 0ab: ifnonnull 10e
      // 0ae: ldc2_w 4115646649708416416
      // 0b1: lload 3
      // 0b2: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ifne 10f
      // 0ba: goto 0c7
      // 0bd: ldc2_w 4113597025412584988
      // 0c0: lload 3
      // 0c1: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: sipush 2532
      // 0ca: ldc2_w 1264115165839937466
      // 0cd: lload 3
      // 0ce: lxor
      // 0cf: pop2
      // 0d0: pop
      // 0d1: ldc "[%s] %s"
      // 0d3: ldc2_w 4115691916194600166
      // 0d6: lload 3
      // 0d7: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 2
      // 0dd: bipush 1
      // 0de: dup
      // 0df: pop2
      // 0e0: anewarray 4
      // 0e3: bipush 1
      // 0e4: dup
      // 0e5: pop2
      // 0e6: dup
      // 0e7: bipush 3
      // 0e8: bipush 4
      // 0e9: iand
      // 0ea: bipush 1
      // 0eb: dup
      // 0ec: pop2
      // 0ed: aload 0
      // 0ee: aastore
      // 0ef: dup
      // 0f0: bipush 3
      // 0f1: bipush 1
      // 0f2: ishr
      // 0f3: dup
      // 0f4: dup
      // 0f5: pop2
      // 0f6: aload 2
      // 0f7: aastore
      // 0f8: ldc2_w 4115201829856203071
      // 0fb: lload 3
      // 0fc: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: goto 10e
      // 104: ldc2_w 4113597025412584988
      // 107: lload 3
      // 108: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: astore 2
      // 10f: ldc2_w 4113987628845882860
      // 112: lload 3
      // 113: invokedynamic M (JJ)Ljava/time/Instant; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w 4115325051808845405
      // 11b: lload 3
      // 11c: invokedynamic M (Ljava/lang/Object;JJ)Ljava/util/Date; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: astore 0
      // 122: sipush 11768
      // 125: ldc2_w 5727445049619770283
      // 128: lload 3
      // 129: lxor
      // 12a: pop2
      // 12b: pop
      // 12c: ldc "<enc:7c47ae7d>"
      // 12e: ldc2_w 4115051608545597162
      // 131: lload 3
      // 132: invokedynamic M (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: bipush 2
      // 138: bipush 1
      // 139: dup
      // 13a: pop2
      // 13b: anewarray 4
      // 13e: bipush 1
      // 13f: dup
      // 140: pop2
      // 141: dup
      // 142: bipush 2
      // 143: bipush 5
      // 144: iand
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: aload 1
      // 149: ldc2_w 4114219282795159971
      // 14c: lload 3
      // 14d: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/text/SimpleDateFormat; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aload 0
      // 153: ldc2_w 4113715203663167092
      // 156: lload 3
      // 157: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aastore
      // 15d: dup
      // 15e: bipush 2
      // 15f: bipush 3
      // 160: ixor
      // 161: dup
      // 162: dup
      // 163: pop2
      // 164: aload 2
      // 165: aastore
      // 166: ldc2_w 4115201829856203071
      // 169: lload 3
      // 16a: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: astore 2
      // 170: aload 1
      // 171: ldc2_w 4114858580470725247
      // 174: lload 3
      // 175: invokedynamic H (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 2
      // 17b: bipush 1
      // 17c: dup
      // 17d: pop2
      // 17e: bipush 3
      // 17f: bipush 2
      // 180: ishr
      // 181: bipush 3
      // 182: bipush 5
      // 183: iand
      // 184: dup_x1
      // 185: dup
      // 186: pop2
      // 187: ldc2_w 4115571387134350272
      // 18a: lload 3
      // 18b: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;ZZJJ)V bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: return
      // 191: astore 0
      // 192: aload 0
      // 193: ldc2_w 4115152705776606481
      // 196: lload 3
      // 197: invokedynamic ì (Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: return
   }

   public SimpleDateFormat getTimestampFormat() {
      long var1 = b ^ 75195036279564L;
      long var10000 = -2000654732942138522L;
      return DATE_FORMAT;
   }

   @Override
   public void info(String var1) {
      long var2 = b ^ 89364162155998L;
      short var10001 = 24029;
      long var10002 = 7889011450349908092L ^ var2;
      var10002 = -3248523619186622703L;
      String var6 = Notification.$("INFO");
      long var10003 = -3251152791005511615L;
      this.ɵ(var6, var1);
   }

   public FileOutput(File param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/output/FileOutput.b J
      // 03: ldc2_w 112440065060046
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 3167058545874692814
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/core/logging/output/FileOutput.Ì ()Ljava/lang/String;
      // 15: aload 0
      // 16: aload 1
      // 17: dup_x1
      // 18: aconst_null
      // 19: aload 1
      // 1a: invokespecial java/lang/Object.<init> ()V
      // 1d: ldc2_w 3169951470069606552
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: putfield org/rusherhack/core/logging/output/FileOutput.ӱ Ljava/io/File;
      // 26: ldc2_w 3169951470069606552
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: putfield org/rusherhack/core/logging/output/FileOutput.ӱ Ljava/io/File;
      // 2f: astore 4
      // 31: aload 4
      // 33: ifnull 6d
      // 36: ldc2_w 3169506923611592814
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 3f: ifeq 63
      // 42: goto 52
      // 45: ldc2_w 3166429325176538363
      // 48: lload 2
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast java/lang/Exception
      // 4e: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 51: athrow
      // 52: bipush 0
      // 53: goto 64
      // 56: ldc2_w 3166429325176538363
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast java/lang/Exception
      // 5f: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 62: athrow
      // 63: bipush 1
      // 64: ldc2_w 3170248683722954404
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 6d: return
   }

   @Override
   public void warn(String var1) {
      long var2 = b ^ 7253412640209L;
      long var8 = -5553846347795369007L;
      Ì();
      short var10002 = 17753;
      long var10003 = 5390124629809826033L ^ var2;
      var10003 = -5556318806401344238L;
      String var11 = C_B3684F.ȭ("G^BQ");
      long var10004 = -5553287858885124018L;
      this.ɵ(var11, var1);

      try {
         var8 = -5556534728322645647L;
         if (Setting.ԉ()) {
            long var10 = -5556503485842478153L;
            Ϯ("iWsM7");
         }
      } catch (class_151 var5) {
         long var10001 = -5553489838194254364L;
         throw a((Exception)var5);
      }
   }

   static {
      long var14 = b ^ 7829349409488L;
      a();
      long var10001 = -1881849323136615242L;
      Ϯ((String)null);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[12];
      int var10 = 0;
      String var9 = "x\u0003-\u0086×I\u0099±]\u000fÓ÷³±\u000b-2\u001eMýÜÑËÑ\u0010-} ®\b\u0003ØZ\u0097N\u0092xc\u009fp\u0000\u0010ÓdÀ\u0019\u009aW\u0012ó(üÝ\u0089\u0080N©¶\u0010)pHy\u0082b +ù\u0018\u008fÂ¤\u0013\u0094Ä\u0010»G´NJx\u008c\u0083éýg\u0087r$¸À\u0010\u0004\u0000\u0007§æQÂmÜ\u008b\u0099k\u0000Ï9\u0007\u0018ùT\u0019\u0005qZ±Þ'uÄC\u009b\u001d\u0000HÖÌ\u0099o\u0017¿\u0093\u008d\u0010x7\u0085\u0084ªN¦yý\u0087ekwªè8(\u0090*b\u009b{_W+èÆUÎù-ZÁULp\u0097¿{°îÒ6óÐÐ¼*E\u009f<ï]?\u0012Wd\u0010q´\u0082SÜÐN+æX-)¦ë\u0004@";
      int var11 = "x\u0003-\u0086×I\u0099±]\u000fÓ÷³±\u000b-2\u001eMýÜÑËÑ\u0010-} ®\b\u0003ØZ\u0097N\u0092xc\u009fp\u0000\u0010ÓdÀ\u0019\u009aW\u0012ó(üÝ\u0089\u0080N©¶\u0010)pHy\u0082b +ù\u0018\u008fÂ¤\u0013\u0094Ä\u0010»G´NJx\u008c\u0083éýg\u0087r$¸À\u0010\u0004\u0000\u0007§æQÂmÜ\u008b\u0099k\u0000Ï9\u0007\u0018ùT\u0019\u0005qZ±Þ'uÄC\u009b\u001d\u0000HÖÌ\u0099o\u0017¿\u0093\u008d\u0010x7\u0085\u0084ªN¦yý\u0087ekwªè8(\u0090*b\u009b{_W+èÆUÎù-ZÁULp\u0097¿{°îÒ6óÐÐ¼*E\u009f<ï]?\u0012Wd\u0010q´\u0082SÜÐN+æX-)¦ë\u0004@"
         .length();
      char var8 = 24;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var21 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = b(var13).intern();
            switch (var21) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     d = var12;
                     h = new String[12];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 931275121654256357L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     byte var25 = -1;
                     j = var31;
                     short var32 = 30166;
                     long var34 = 1877245809561202547L ^ var14;
                     long var35 = -1881663527288944109L;
                     DATE_FORMAT = new SimpleDateFormat(C_B3684F.ȭ("fifi2]R={t?XW*r}%cl"));
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var27;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "/:k~ý.\u001c*¦^VFú\u0093×\u008b\u0010¼C°\u0089É\u0085\u009b\u0099;\u0000\u0086\u0087b\u0099Qä";
                  var11 = "/:k~ý.\u001c*¦^VFú\u0093×\u008b\u0010¼C°\u0089É\u0085\u009b\u0099;\u0000\u0086\u0087b\u0099Qä".length();
                  var8 = 16;
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var21 = 0;
         }
      }
   }

   private void Ѷ(Path param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/logging/output/FileOutput.b J
      // 003: ldc2_w 110418417784273
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 4
      // 00b: aload 1
      // 00c: ifnull 281
      // 00f: aload 1
      // 010: ldc2_w 5976166130879812960
      // 013: lload 2
      // 014: pop2
      // 015: pop2
      // 016: invokeinterface java/nio/file/Path.toFile ()Ljava/io/File; 1
      // 01b: dup
      // 01c: astore 1
      // 01d: ldc2_w 5972508956452780044
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual java/io/File.exists ()Z
      // 026: ifne 046
      // 029: aload 1
      // 02a: ldc2_w 5975241054475138115
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual java/io/File.mkdirs ()Z
      // 033: ifeq 281
      // 036: goto 046
      // 039: ldc2_w 5975828785146396132
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast java/lang/Exception
      // 042: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 045: athrow
      // 046: sipush 9127
      // 049: ldc2_w 3886168692056100363
      // 04c: lload 2
      // 04d: lxor
      // 04e: pop2
      // 04f: pop
      // 050: ldc_w "4B,F+WvO7D"
      // 053: ldc2_w 5973419971045211934
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/String
      // 05c: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 05f: pop
      // 060: new java/io/File
      // 063: dup
      // 064: aload 1
      // 065: sipush 20795
      // 068: ldc2_w 5638227194350730385
      // 06b: lload 2
      // 06c: lxor
      // 06d: pop2
      // 06e: pop
      // 06f: ldc_w "<enc:1f122cbb>"
      // 072: ldc2_w 5972792971347950866
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/String
      // 07b: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 07e: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 081: dup
      // 082: astore 0
      // 083: ldc2_w 5972508956452780044
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual java/io/File.exists ()Z
      // 08c: ifeq 134
      // 08f: sipush 12449
      // 092: ldc2_w 4973619339666562312
      // 095: lload 2
      // 096: lxor
      // 097: pop2
      // 098: pop
      // 099: ldc_w "}PvO7D"
      // 09c: ldc2_w 5973419971045211934
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/String
      // 0a5: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0a8: bipush 2
      // 0a9: bipush 3
      // 0aa: ixor
      // 0ab: dup
      // 0ac: dup
      // 0ad: pop2
      // 0ae: anewarray 4
      // 0b1: bipush 1
      // 0b2: dup
      // 0b3: pop2
      // 0b4: dup
      // 0b5: bipush 3
      // 0b6: bipush 3
      // 0b7: ixor
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: aload 0
      // 0bc: ldc2_w 5976054883813232831
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual java/io/File.lastModified ()J
      // 0c5: ldc2_w 5972974580673479859
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: aastore
      // 0cf: ldc2_w 5972939067350563527
      // 0d2: lload 2
      // 0d3: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/output/FileOutput.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: astore 5
      // 0da: new java/io/File
      // 0dd: dup
      // 0de: aload 1
      // 0df: aload 5
      // 0e1: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0e4: astore 6
      // 0e6: aload 0
      // 0e7: aload 6
      // 0e9: ldc2_w 5973183569731805059
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast java/io/File
      // 0f2: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 0f5: ifeq 160
      // 0f8: aload 0
      // 0f9: ldc2_w 5971857299588677169
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/io/File
      // 102: invokestatic org/rusherhack/core/utils/IOUtils.createFile (Ljava/io/File;)Z
      // 105: ifeq 160
      // 108: goto 118
      // 10b: ldc2_w 5975828785146396132
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/Exception
      // 114: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 117: athrow
      // 118: aload 4
      // 11a: aload 0
      // 11b: ldc2_w 5972595809362547079
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: putfield org/rusherhack/core/logging/output/FileOutput.ӱ Ljava/io/File;
      // 124: goto 160
      // 127: ldc2_w 5975828785146396132
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/Exception
      // 130: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 133: athrow
      // 134: aload 0
      // 135: ldc2_w 5971857299588677169
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/io/File
      // 13e: invokestatic org/rusherhack/core/utils/IOUtils.createFile (Ljava/io/File;)Z
      // 141: ifeq 160
      // 144: aload 4
      // 146: aload 0
      // 147: ldc2_w 5972595809362547079
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: putfield org/rusherhack/core/logging/output/FileOutput.ӱ Ljava/io/File;
      // 150: goto 160
      // 153: ldc2_w 5975828785146396132
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/Exception
      // 15c: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15f: athrow
      // 160: new java/io/File
      // 163: dup
      // 164: aload 1
      // 165: sipush 19827
      // 168: ldc2_w 3103148634812571870
      // 16b: lload 2
      // 16c: lxor
      // 16d: pop2
      // 16e: pop
      // 16f: ldc_w "~b|xvfz"
      // 172: ldc2_w 5972792971347950866
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast java/lang/String
      // 17b: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 17e: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 181: dup
      // 182: astore 5
      // 184: ldc2_w 5972508956452780044
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: invokevirtual java/io/File.exists ()Z
      // 18d: ifne 1ae
      // 190: aload 5
      // 192: ldc2_w 5975241054475138115
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: invokevirtual java/io/File.mkdirs ()Z
      // 19b: ifeq 281
      // 19e: goto 1ae
      // 1a1: ldc2_w 5975828785146396132
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast java/lang/Exception
      // 1aa: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ad: athrow
      // 1ae: aload 1
      // 1af: ldc2_w 5972262111485668502
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 1b8: dup
      // 1b9: astore 6
      // 1bb: arraylength
      // 1bc: istore 1
      // 1bd: bipush 2
      // 1be: bipush 5
      // 1bf: iand
      // 1c0: bipush 1
      // 1c1: dup
      // 1c2: pop2
      // 1c3: dup
      // 1c4: istore 0
      // 1c5: iload 1
      // 1c6: if_icmpge 281
      // 1c9: aload 6
      // 1cb: iload 0
      // 1cc: aaload
      // 1cd: astore 7
      // 1cf: ldc2_w 5972395163890460993
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokestatic java/lang/System.currentTimeMillis ()J
      // 1d8: aload 7
      // 1da: ldc2_w 5976054883813232831
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: invokevirtual java/io/File.lastModified ()J
      // 1e3: lsub
      // 1e4: lstore 8
      // 1e6: aload 7
      // 1e8: ldc2_w 5975363461599902697
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 1f1: sipush 10175
      // 1f4: ldc2_w 3712007352990108186
      // 1f7: lload 2
      // 1f8: lxor
      // 1f9: pop2
      // 1fa: pop
      // 1fb: ldc_w "vO7D"
      // 1fe: ldc2_w 5973419971045211934
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: checkcast java/lang/String
      // 207: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 20a: ldc2_w 5975745403245415388
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast java/lang/String
      // 213: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 216: ifeq 27a
      // 219: lload 8
      // 21b: ldc2_w 5972009185316816034
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: getstatic java/util/concurrent/TimeUnit.DAYS Ljava/util/concurrent/TimeUnit;
      // 224: getstatic org/rusherhack/core/logging/output/FileOutput.j J
      // 227: ldc2_w 5972195039156169095
      // 22a: lload 2
      // 22b: pop2
      // 22c: pop2
      // 22d: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 230: lcmp
      // 231: ifle 27a
      // 234: goto 244
      // 237: ldc2_w 5975828785146396132
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: checkcast java/lang/Exception
      // 240: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 243: athrow
      // 244: new java/io/File
      // 247: aload 7
      // 249: dup_x1
      // 24a: dup
      // 24b: pop2
      // 24c: dup
      // 24d: aload 5
      // 24f: aload 7
      // 251: ldc2_w 5975363461599902697
      // 254: lload 2
      // 255: pop2
      // 256: pop2
      // 257: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 25a: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 25d: ldc2_w 5973183569731805059
      // 260: lload 2
      // 261: pop2
      // 262: pop2
      // 263: checkcast java/io/File
      // 266: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 269: pop
      // 26a: goto 27a
      // 26d: ldc2_w 5975828785146396132
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: checkcast java/lang/Exception
      // 276: invokestatic org/rusherhack/core/logging/output/FileOutput.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 279: athrow
      // 27a: iinc 0 1
      // 27d: iload 0
      // 27e: goto 1c5
      // 281: return
   }

   public static void Ϯ(String var0) {
      Č = var0;
   }

   public static String Ì() {
      return Č;
   }

   private static Exception a(Exception var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32581;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/logging/output/FileOutput", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/core/logging/output/FileOutput" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 41;
               case 1 -> 14;
               case 2 -> 28;
               case 3 -> 31;
               case 4 -> 0;
               case 5 -> 58;
               case 6 -> 6;
               case 7 -> 34;
               case 8 -> 7;
               case 9 -> 53;
               case 10 -> 39;
               case 11 -> 10;
               case 12 -> 36;
               case 13 -> 26;
               case 14 -> 54;
               case 15 -> 30;
               case 16 -> 17;
               case 17 -> 40;
               case 18 -> 29;
               case 19 -> 35;
               case 20 -> 56;
               case 21 -> 63;
               case 22 -> 24;
               case 23 -> 59;
               case 24 -> 37;
               case 25 -> 15;
               case 26 -> 46;
               case 27 -> 9;
               case 28 -> 51;
               case 29 -> 12;
               case 30 -> 44;
               case 31 -> 62;
               case 32 -> 23;
               case 33 -> 42;
               case 34 -> 19;
               case 35 -> 33;
               case 36 -> 27;
               case 37 -> 47;
               case 38 -> 13;
               case 39 -> 4;
               case 40 -> 18;
               case 41 -> 8;
               case 42 -> 52;
               case 43 -> 21;
               case 44 -> 5;
               case 45 -> 49;
               case 46 -> 11;
               case 47 -> 60;
               case 48 -> 20;
               case 49 -> 45;
               case 50 -> 38;
               case 51 -> 22;
               case 52 -> 50;
               case 53 -> 55;
               case 54 -> 16;
               case 55 -> 57;
               case 56 -> 43;
               case 57 -> 32;
               case 58 -> 1;
               case 59 -> 25;
               case 60 -> 61;
               case 61 -> 48;
               case 62 -> 3;
               default -> 2;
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

   private static void a() {
      k[0] = "23\u0010\u0005 \u0014.)\u0012Y:\u0000>*YH=\u00138o\u001bD5\u00064/\u0010\u0005=\u0014)1\u0002_|'4-\u0012d'\u0015-4\u0003";
      k[1] = "J&1tC\u0004E?3;>\u0019M7+p)\u0011T\"\u0001z\u001f\u001dA3";
      k[2] = "bUb\u001d\u0007B~O`A\u001dVnL+P\u001aEh\tvV\u0001CdIb\u001d&RySl]\u0012";
      k[3] = boolean.class;
      l[3] = "java/lang/Boolean";
      k[4] = "N} \n1\u0002Er1EL\u001aVu8\f";
      k[5] = "g\u000fy 4lb@I(v`";
      k[6] = "oB.,U\u0012dM?c>\u0006fF(9\u0012\u0011k";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "t+\u001c>\u0005\u0004h1\u001eb\u001f\u0010x2Us\u001b\u0018~7\u000f>\u001e\u001ck5Ub\u0012\u001f\u007f<\t>Ț";
      k[9] = "\u0018STm\u0000V\u001b]\fjGT\u0017\u001crmZP";
      k[10] = "\u0014}`J\u0000'\bgb\u0016\u001a3\u0018d)\u0007\u001d \u001e!i\u000b\u0006;\u001dfd\u0005\u0006;\u0014a)\u0010\u000b\"\u001e!I\u000b\u0006;\u001dfd\u0005\u0006;\u0014a";
      k[11] = "pi\u0010We6se\u0003\u0018\u0002,i|\u0007X?";
      k[12] = "K6\u001cHo\u0003W,\u001e\u0014u\u0017G/U\u0005r\u0004Aj\u000e\u0012t\u001aWj2)H\u0002M(\b";
      k[13] = "2OC\u0016\u0016T,GYY|@,K";
      k[14] = "=\u00033n2\u000fH#8a#@)-3j'\u001a]";
      k[15] = "c\u0003&\"\bLh\f7muYz\u00165.";
      k[16] = long.class;
      l[16] = "java/lang/Long";
      k[17] = "|c\u001bW:\u0000bk\u0001\u0018w\u001axa\u0018Df\u0010xvCb}\u0018sW\u0003_`";
      k[18] = ".j(+\u001f\u0010[O-d/\u0018\u0019Cy";
      k[19] = "`Fq@#EkI`\u000fAFd@";
      k[20] = "\r;\u001dvUp\u00064\f94~\r?\bc";
      k[21] = "E\u0018#\u0017s\u001c\u0003\u0004{C\u0012\u001a\u001d\u0005\u007f\\i\u007fD\f!\u0017b\u0016E\b.H\u0012";
      k[22] = "+\u0007v)6g(A{Q\u0094\u0006tM(,jt*Vb-P";
      k[23] = "(^yAN>nB!\u0015/2~S\u0002\u0019J0\u0013\u00154ARgaK/\u000bS]";
      k[24] = "ZmgZ#w\u001cq?\u000eBp\bg&.%x\u0000r;\u0006.\u0014\u000bx?RzqPp7PB";
      k[25] = "A\u0011\u001d ;?BW\u0010XУ^\u001aV\u001b#&%\u001a\u0011\u0018?]c\u001c\u001a\u000f(9oC\u0010\u0000X";
      k[26] = "MR\u0013xw\rM\u0015\u0010d\f\n\u0014a\u001bgavH^G2m\u0015\u000eB\u001ff\f";
      k[27] = "Wv;G(9\u0018q5@\u0011#\u000fuY\u0000m'\u00103%Oj)\u0017\n";
      k[28] = "fA 5&m8Zj4\u001cr:]j\u0017}c<1+8-bfCu#gc\\\u000btw-o5\npxr\u001f";
      k[29] = "6.\u001a+/\u00195h\u0017S xou\u001bi6C5+O4ID2zO,r\u001el.\u0012S";
      k[30] = "2\u0003\\u`y1EQ\rɻ\u0018mI\u0002p<j3RHq\u0006\"'\bN7t|<BO\r; fDCi7\u007flK3";
      k[31] = "\u0011(\f\u000eu\u001b\u0010<Ccj\f\u001b2T\u001f\u0004Z\u000f'F\u001cc\b\u001ffGc>\u001bP*\u0007\u0011`\u0000\u001a+=";
      k[32] = "\u0006\u0014KW\u001e]\u0005RF/4u?csa?f&gx/\bCRCU_\tW\u001d";
      k[33] = "\u0002\u0010\t\rHFT\u0001V\u00073G\u000e8\u000f\u0003WZ\u0012}\u0004\u0003V\u0002Q\u0018_\u000b^\u0000i\u0017\n\u0002\n\u0003\fL\u0002\n\b;";
      k[34] = "K]\u0007\u001e\u0011\u0010\rA_Jp\u0017\u0011WFa\u0011\u0017\u001dW:D\u0011\u0003\u001fSKEK\nK,";
      k[35] = "X}POu+\u0004a\u001f\u001dIǵa6EIxa\b7AF'\u0011\\4\u0011\u000b9uPk\u001b\u0004I";
      k[36] = "_\u0019z%9a\u0019\u0005\"qXm\t\u0014\u001f}\"o\u0002\u0014\tu<odS6)ic\u0007\u0015*q=\u0002";
      k[37] = "H\u0013Iu&(DQ\u0010lX,\u0002\fAs5\t\u0019\u0005E\u000fc6EPIl%*\u001d\u0004(5=xI\u0011A49w\u0016a";
      k[38] = "N+j.trMmgV}~WMd3\u007fhWx`.\\tQtl*\u0012cT h'bb@o\u0005";
      k[39] = "nb]\f\u000fn8s\u0002\u0006t_L^af\u001f~beA\u001bIo=o";
      k[40] = "&$K\n\u0016M%bFrΖ,yn\u0015\u000fJ^'u_\u000ep\u0011{/Y\u0002\u0014\u001d$%Vr";
      k[41] = "[pZs\u000f^\u0007l\u0015!3եb;Ou\u0002\u0014\u000b:Kz]d";
      k[42] = "k\u000b\u0005\u0014\u0017\f2\b\u0014\u0006+ȒVW\u001eGV\r$\t\u0005\rW7l\u001d_\u000b\u0011E2\u0006\u0015\n+";
      k[43] = "^O\naa}\u0004\u0011^<\u001e>\u0018O\u0002'E:\u000bE\u0007\u0007d/\tCdf&w\u001f^\u0000jy}\u0010.";
      k[44] = "x5\u0013\u0014\f\u001b|7\r\u00145\rl1\u0010HS\u001aM*\u000fHp\u0007u/\u000b^5\fu.S\u001dPW}&Q%";
      k[45] = "\u0018f|O-e^z$\u001bLzDO(\u0002,\u0006\u001dj(\u00057}\u001d-+\u0019L";
      k[46] = "4b[\u0007pBr~\u0003S\u0011L\u007fr\u001dJj!5vY\u0007aH4rVX\u0011";
      k[47] = ";\u0012:\u001d\u001e18T7eҁPeYhT\u00193#E0\u0000";
      k[48] = "\u0018\\YXz\b^@\u0001\f\u001b\u0011NK\r\fv7D-_\u0018&ZBN\u0019\u0004~\u000e#\u0017\u0001V*\u001bJ\u0016\u0005Yuk";
      k[49] = "\u001eA}\u001d`u\u0012\u0003$\u0004\u001eeTR`\nEfTRz\bB}`Rx\n\u001e!_\u000e-\u0006}gCVyg$j\u001fN&\u0015zqUO\u001c]{%\u001fCu\\\u007f*@3&\u0002!+^Z'\u0006.t.\u000e$VcjJ\u0002{\\l\u001a";
      k[50] = "kpy~|l5k3\u007fF\u007f*M-{:oQ:-<wn8;)3(\u001e";
      k[51] = "y>F,2\u0017v;J%PPF`Vm-F4>M',||*\u0017!j\u000e\"1] P";
      k[52] = "ja+LpZ4zaMJF7k\u007fX6(ja+LpZ4zaMJA;\u007f$[{\u00194+j1pXal C.C+m\u001a";
      k[53] = "\t7\u0007\u0006*%\u0019~\u0005T\u0015=\fb\u001cSR-el\u0005[,{\u00007\rS.C\t7\u0007\u0006*%\u0019~\u0005T\u0015";
      k[54] = "\nv\u0015@JtXfTA5}A\u007f\u0000;\noY`\\GEhWge\n[c@g\u0002XK\"A\u0018";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1469948332562642L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1469948332562642L, 0L);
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
               var23 = b(1469948332562642L, 0L);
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
         if (var8 != 'H' && var8 != 'u' && var8 != 'h' && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("org/rusherhack/core/logging/output/FileOutput" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
