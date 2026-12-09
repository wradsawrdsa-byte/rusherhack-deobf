package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.local.LocalAccess;

public final class C_29F126 {
   public static final File Ӎ;
   public static final File ʯ;
   private static final long a = C_D10D50.a(2310739753788400853L, 8618801130721388650L, MethodHandles.lookup().lookupClass()).a(199008739471145L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[26];
   private static final String[] f = new String[26];

   public static File Ȕ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_29F126.a J
      // 03: ldc2_w 131020577397338
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -7217766877934073312
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 2
      // 12: new java/io/File
      // 15: dup
      // 16: ldc2_w -7218328322029517250
      // 19: lload 0
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/C_29F126.Ӎ Ljava/io/File;
      // 1f: sipush 20040
      // 22: ldc2_w 6124526849336649594
      // 25: lload 0
      // 26: lxor
      // 27: pop2
      // 28: pop
      // 29: ldc "DHGZCFFM"
      // 2b: ldc2_w -7218011492361349465
      // 2e: lload 0
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/lang/String
      // 34: pop
      // 35: ldc "password"
      // 37: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 3a: dup
      // 3b: astore 3
      // 3c: ldc2_w -7217938692667529244
      // 3f: lload 0
      // 40: pop2
      // 41: pop2
      // 42: invokevirtual java/io/File.exists ()Z
      // 45: aload 2
      // 46: ifnull b2
      // 49: ifeq 6b
      // 4c: goto 5c
      // 4f: ldc2_w -7217463916597955829
      // 52: lload 0
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/C_29F126.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 3
      // 5d: areturn
      // 5e: ldc2_w -7217463916597955829
      // 61: lload 0
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/C_29F126.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: new java/io/File
      // 6e: dup
      // 6f: ldc2_w -7217563654552693264
      // 72: lload 0
      // 73: pop2
      // 74: pop2
      // 75: getstatic org/rusherhack/client/C_29F126.ʯ Ljava/io/File;
      // 78: sipush 22108
      // 7b: ldc2_w 2480971697227546471
      // 7e: lload 0
      // 7f: lxor
      // 80: pop2
      // 81: pop
      // 82: ldc "<enc:5f8cd1e5>"
      // 84: ldc2_w -7218221203516897649
      // 87: lload 0
      // 88: pop2
      // 89: pop2
      // 8a: checkcast java/lang/String
      // 8d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 90: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 93: dup
      // 94: astore 3
      // 95: aload 2
      // 96: ifnull b6
      // 99: ldc2_w -7217938692667529244
      // 9c: lload 0
      // 9d: pop2
      // 9e: pop2
      // 9f: invokevirtual java/io/File.exists ()Z
      // a2: goto b2
      // a5: ldc2_w -7217463916597955829
      // a8: lload 0
      // a9: pop2
      // aa: pop2
      // ab: checkcast net/minecraft/class_151
      // ae: invokestatic org/rusherhack/client/C_29F126.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b1: athrow
      // b2: ifeq b7
      // b5: aload 3
      // b6: areturn
      // b7: aconst_null
      // b8: areturn
   }

   public static File Á() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_29F126.a J
      // 03: ldc2_w 108530462761370
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -2299858536059915808
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 2
      // 12: new java/io/File
      // 15: dup
      // 16: ldc2_w -2300410055970947586
      // 19: lload 0
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/C_29F126.Ӎ Ljava/io/File;
      // 1f: sipush 26657
      // 22: ldc2_w 5086732918692674263
      // 25: lload 0
      // 26: lxor
      // 27: pop2
      // 28: pop
      // 29: ldc "AZQ[ZHYL"
      // 2b: ldc2_w -2300093289379254937
      // 2e: lload 0
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/lang/String
      // 34: pop
      // 35: ldc "username"
      // 37: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 3a: dup
      // 3b: astore 3
      // 3c: ldc2_w -2300021520474940380
      // 3f: lload 0
      // 40: pop2
      // 41: pop2
      // 42: invokevirtual java/io/File.exists ()Z
      // 45: aload 2
      // 46: ifnull b2
      // 49: ifeq 6b
      // 4c: goto 5c
      // 4f: ldc2_w -2299510569248634677
      // 52: lload 0
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/C_29F126.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 3
      // 5d: areturn
      // 5e: ldc2_w -2299510569248634677
      // 61: lload 0
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/C_29F126.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: new java/io/File
      // 6e: dup
      // 6f: ldc2_w -2299644494698861008
      // 72: lload 0
      // 73: pop2
      // 74: pop2
      // 75: getstatic org/rusherhack/client/C_29F126.ʯ Ljava/io/File;
      // 78: sipush 12286
      // 7b: ldc2_w 670627040566557970
      // 7e: lload 0
      // 7f: lxor
      // 80: pop2
      // 81: pop
      // 82: ldc "<enc:685d9816>"
      // 84: ldc2_w -2300301936421126833
      // 87: lload 0
      // 88: pop2
      // 89: pop2
      // 8a: checkcast java/lang/String
      // 8d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 90: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 93: dup
      // 94: astore 3
      // 95: aload 2
      // 96: ifnull b6
      // 99: ldc2_w -2300021520474940380
      // 9c: lload 0
      // 9d: pop2
      // 9e: pop2
      // 9f: invokevirtual java/io/File.exists ()Z
      // a2: goto b2
      // a5: ldc2_w -2299510569248634677
      // a8: lload 0
      // a9: pop2
      // aa: pop2
      // ab: checkcast net/minecraft/class_151
      // ae: invokestatic org/rusherhack/client/C_29F126.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b1: athrow
      // b2: ifeq b7
      // b5: aload 3
      // b6: areturn
      // b7: aconst_null
      // b8: areturn
   }

   static {
      long var9 = a ^ 79767852109711L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[22];
      int var5 = 0;
      String var4 = "Ò/ÿ\fU\u001d\u009b·Kÿ\u009bbU\u0003DÖ\u0010®ßR~c\u009c\u000e0/\u0002å>Ã\u009b\u0003À \u008c\u0088¦\u000fù\u001aÒÞ\ty~¡ïéþz²yí\rí\\û\u0080\u000eÑ/4>L¾\u0093\u0010Q[*á\u0085lm~´)\u001a\"6E8C Ó\u0018!éFÕ!0»\u008cY·ìf\u0012\tQ/4cÆ\u000f\u0015q<ÁªSÄã\u0012·\u0010rGSÚ\u0015ì\u000e)9\u0002\u0088\u0010¬W\u001e\u0018\u0010r¡ø\u0080\u001aAÀ\u0084\u0083¢þï¸\\8= ÷Sa\u00161Û\u0015\u0010C\u0007#¹°\u0082Ì-Í¥Îz\u008e7SNÌ\u0002ãÅ#KÔê \u00ada7\u0015Ý*\u000f*x\u009b \u008a#â,\u000bÎ£\u0095Bð\u009d_µ\u0096þv¾£âÛ\u009a\u0010\u0099Øb\u00852Á\u009b8¶BjfÁ`mæ J\u0087\tZ\u009e\\¾Àa\u001dméfnÜn\u000fLcþUÓùá\u0096o_¨Qú\u0001\u0014(ö\u009d8Qg½ú^$z\u008fs=\u00901Ü\u0096_iño?û)$ce¥\u00023ÝÜs`ê\u0086d@VÂ ÊÄ!.ËÊÅÆÒJE¶iî\u007fü\u008b}(ïÕ\u001cÂ{\u0017e\"\u0080\nÜ\u0085R\u0010\u0017óu\u0003-b Ø\u0095Ýä.´^Ñ\u008b êÃÆ\u0006\u009b¦\u001cÈÞY¡P\u008f\u0016°\u0082\u0007Bãíö'v])\u0016Â#¿)ïÒ\u0018\u001fvå\u0091\u0016kP\u0016IÒ^N)Òo\u0093\u008a\u0003=@ó°þè\u0018(9é\u0094ÇD\u00adN\u0006\u0088g1ÌZø\u000eqBw~f\u0091Æu\u0018©wü·±Ì\u0092Í\u000e\t(å~\u000f®ç¨,\u0087KCV°\u009a \u000e\u0086O\u008f`=@'tîä\b|ý\u0010Î\u000fæ\u0016\"}DÎ\u00ad£ÈËÏD{A³\u0010\u0088TD\u0090tÎ~\u009a\u0014\u008f\u000bWûL°\u0094";
      int var6 = "Ò/ÿ\fU\u001d\u009b·Kÿ\u009bbU\u0003DÖ\u0010®ßR~c\u009c\u000e0/\u0002å>Ã\u009b\u0003À \u008c\u0088¦\u000fù\u001aÒÞ\ty~¡ïéþz²yí\rí\\û\u0080\u000eÑ/4>L¾\u0093\u0010Q[*á\u0085lm~´)\u001a\"6E8C Ó\u0018!éFÕ!0»\u008cY·ìf\u0012\tQ/4cÆ\u000f\u0015q<ÁªSÄã\u0012·\u0010rGSÚ\u0015ì\u000e)9\u0002\u0088\u0010¬W\u001e\u0018\u0010r¡ø\u0080\u001aAÀ\u0084\u0083¢þï¸\\8= ÷Sa\u00161Û\u0015\u0010C\u0007#¹°\u0082Ì-Í¥Îz\u008e7SNÌ\u0002ãÅ#KÔê \u00ada7\u0015Ý*\u000f*x\u009b \u008a#â,\u000bÎ£\u0095Bð\u009d_µ\u0096þv¾£âÛ\u009a\u0010\u0099Øb\u00852Á\u009b8¶BjfÁ`mæ J\u0087\tZ\u009e\\¾Àa\u001dméfnÜn\u000fLcþUÓùá\u0096o_¨Qú\u0001\u0014(ö\u009d8Qg½ú^$z\u008fs=\u00901Ü\u0096_iño?û)$ce¥\u00023ÝÜs`ê\u0086d@VÂ ÊÄ!.ËÊÅÆÒJE¶iî\u007fü\u008b}(ïÕ\u001cÂ{\u0017e\"\u0080\nÜ\u0085R\u0010\u0017óu\u0003-b Ø\u0095Ýä.´^Ñ\u008b êÃÆ\u0006\u009b¦\u001cÈÞY¡P\u008f\u0016°\u0082\u0007Bãíö'v])\u0016Â#¿)ïÒ\u0018\u001fvå\u0091\u0016kP\u0016IÒ^N)Òo\u0093\u008a\u0003=@ó°þè\u0018(9é\u0094ÇD\u00adN\u0006\u0088g1ÌZø\u000eqBw~f\u0091Æu\u0018©wü·±Ì\u0092Í\u000e\t(å~\u000f®ç¨,\u0087KCV°\u009a \u000e\u0086O\u008f`=@'tîä\b|ý\u0010Î\u000fæ\u0016\"}DÎ\u00ad£ÈËÏD{A³\u0010\u0088TD\u0090tÎ~\u009a\u0014\u008f\u000bWûL°\u0094"
         .length();
      char var3 = 16;
      int var15 = -1;

      label44:
      while (true) {
         String var18 = var4.substring(++var15, var15 + var3);
         short var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var18.getBytes("ISO-8859-1"));
            String var64 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var64;
                  if ((var15 += var3) >= var6) {
                     b = var7;
                     c = new String[22];
                     short var67 = 9068;
                     long var83 = 13446776197996433L ^ var9;
                     long var84 = -8214205700434738318L;
                     String var68 = "user.home";
                     long var85 = -8214053666585689067L;
                     String var69 = System.getProperty(var68);
                     short var86 = 10507;
                     long var10004 = 7174647813922706928L ^ var9;
                     var10004 = -8212729901603957926L;
                     ʯ = new File(var69, C_1F2043.ӭ("<enc:3f6edaf8>"));
                     short var20 = 25083;
                     long var39 = 2212373586139815199L ^ var9;
                     long var40 = -8214205700434738318L;
                     String var21 = "os.name";
                     long var41 = -8214053666585689067L;
                     String var22 = System.getProperty(var21);
                     long var42 = -8214320479877319746L;
                     long var70 = -8212665286818348416L;
                     String var11 = var22.toLowerCase(Locale.ROOT);
                     long var23 = -8213668805288017883L;
                     File var12 = ʯ;
                     var10001 = 240;
                     long var71 = 3437761173581790233L ^ var9;
                     long var72 = -8212729901603957926L;
                     String var44 = C_1F2043.ӭ("<enc:2cd92fd>");
                     long var73 = -8214540183526135046L;
                     File var27;
                     if (var11.contains(var44)) {
                        short var24 = 22247;
                        long var45 = 7815097300271770113L ^ var9;
                        long var46 = -8214205700434738318L;
                        String var25 = "user.home";
                        long var47 = -8214053666585689067L;
                        String var26 = System.getProperty(var25);
                        long var48 = -8214265341046688064L;
                        long var74 = -8214265341046688064L;
                        short var87 = 10641;
                        var10004 = 2400506813139834225L ^ var9;
                        short var95 = 16835;
                        long var10005 = 6939236186205109567L ^ var9;
                        String var13 = var26 + File.separator + "AppData" + File.separator + "Local";
                        short var88 = 4995;
                        var10004 = 6833600793824751462L ^ var9;
                        var27 = new File(var13, "rusherhack");
                     } else {
                        var10001 = 14885;
                        long var75 = 2584245663674025677L ^ var9;
                        long var76 = -8212729901603957926L;
                        String var50 = C_1F2043.ӭ("<enc:14cb5250>");
                        long var77 = -8214540183526135046L;
                        if (var11.contains(var50)) {
                           short var28 = 32761;
                           long var51 = 7793575387593507602L ^ var9;
                           long var52 = -8214205700434738318L;
                           String var29 = "qpnkmu}uv|fyl";
                           long var53 = -8214415597057672842L;
                           String var16;
                           if ((var16 = System.getenv(var29)) == null) {
                              short var30 = 3040;
                              long var54 = 79398943179175704L ^ var9;
                              long var55 = -8212729901603957926L;
                              String var31 = C_1F2043.ӭ("<enc:3300d3bf>");
                              long var56 = -8214053666585689067L;
                              String var32 = System.getProperty(var31);
                              long var57 = -8214265341046688064L;
                              long var78 = -8214265341046688064L;
                              short var89 = 27467;
                              var10004 = 2309260023609268129L ^ var9;
                              short var98 = 15340;
                              long var103 = 9142030082706491139L ^ var9;
                              var16 = var32 + File.separator + ".local" + File.separator + "share";
                           }

                           short var90 = 16994;
                           var10004 = 3376443555800497795L ^ var9;
                           var27 = new File(var16, "rusherhack");
                        } else {
                           var10001 = 22165;
                           long var79 = 8263121716800498287L ^ var9;
                           long var80 = -8214205700434738318L;
                           long var81 = -8214540183526135046L;
                           if (var11.contains("mac")) {
                              short var33 = 5707;
                              long var59 = 754144825179695782L ^ var9;
                              long var60 = -8212729901603957926L;
                              String var34 = C_1F2043.ӭ("<enc:5db4e558>");
                              long var61 = -8214053666585689067L;
                              String var35 = System.getProperty(var34);
                              long var62 = -8214265341046688064L;
                              long var82 = -8214265341046688064L;
                              short var91 = 26897;
                              var10004 = 5378437184604870141L ^ var9;
                              short var101 = 8976;
                              long var104 = 4720024474069852146L ^ var9;
                              String var17 = var35 + File.separator + "Library" + File.separator + "Application Support";
                              short var92 = 16994;
                              var10004 = 3376443555800497795L ^ var9;
                              var12 = new File(var17, "rusherhack");
                           }

                           var27 = var12;
                        }
                     }

                     Ӎ = var27;
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var64;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label44;
                  }

                  var4 = "öYcW\u0092\u00066\u0092xºõw°\u008b¡ôVß·\u009f\u0013²-k_b2 ù;½Ø\u0010ò\u0089ý\u001cÏÉAº\u0005\u008e´\nTÖî\u001d";
                  var6 = "öYcW\u0092\u00066\u0092xºõw°\u008b¡ôVß·\u009f\u0013²-k_b2 ù;½Ø\u0010ò\u0089ý\u001cÏÉAº\u0005\u008e´\nTÖî\u001d".length();
                  var3 = ' ';
                  var15 = -1;
            }

            var18 = var4.substring(++var15, var15 + var3);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29420;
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
            throw new RuntimeException("org/rusherhack/client/C_29F126", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_29F126" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 51;
               case 1 -> 32;
               case 2 -> 27;
               case 3 -> 47;
               case 4 -> 58;
               case 5 -> 53;
               case 6 -> 48;
               case 7 -> 45;
               case 8 -> 25;
               case 9 -> 52;
               case 10 -> 42;
               case 11 -> 17;
               case 12 -> 5;
               case 13 -> 40;
               case 14 -> 19;
               case 15 -> 41;
               case 16 -> 30;
               case 17 -> 8;
               case 18 -> 50;
               case 19 -> 36;
               case 20 -> 28;
               case 21 -> 60;
               case 22 -> 14;
               case 23 -> 63;
               case 24 -> 0;
               case 25 -> 46;
               case 26 -> 22;
               case 27 -> 15;
               case 28 -> 10;
               case 29 -> 29;
               case 30 -> 59;
               case 31 -> 62;
               case 32 -> 7;
               case 33 -> 26;
               case 34 -> 31;
               case 35 -> 61;
               case 36 -> 37;
               case 37 -> 9;
               case 38 -> 35;
               case 39 -> 11;
               case 40 -> 43;
               case 41 -> 49;
               case 42 -> 38;
               case 43 -> 4;
               case 44 -> 20;
               case 45 -> 23;
               case 46 -> 13;
               case 47 -> 21;
               case 48 -> 55;
               case 49 -> 34;
               case 50 -> 18;
               case 51 -> 6;
               case 52 -> 33;
               case 53 -> 39;
               case 54 -> 1;
               case 55 -> 12;
               case 56 -> 16;
               case 57 -> 56;
               case 58 -> 54;
               case 59 -> 44;
               case 60 -> 2;
               case 61 -> 24;
               case 62 -> 57;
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
      e[0] = "XzA!v\u000eD`C}l\u001aTc\blh\u0012RfR!m\u0016Gd\b}a\u0015SmT!ĝ";
      e[1] = "\u0019y\u0016\u0018QD\u0012v\u0007W,\\\u0001q\u000e\u001e";
      e[2] = ")D\u0012\u0005S\u001e7L\bJ1\u0004 D\b\u0001";
      e[3] = " (Q\u001fPI%ga\u0017\u0012E";
      e[4] = "\u0012V*Q\fO\u000eL(\r\u0016[\u001eOc\u001c\u0012S\u0018J9Q\u001fJ\u0014\n8\u000b\u0017V\u000e\n\u0004\u0011\u000eO\tf8\u0016\u0012^\u0018V";
      e[5] = "M\u000bH\u007f\neF\u0004Y0wpT\u001e[s";
      e[6] = "\u0015\u0010l7][\u001e\u001f}x0_\u001e\u0003I3\u0002B\u001a\u001fy3";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "marG[\\q{p\u001bAHax;\nE@g}aGԊ";
      e[9] = "\u001c\u0006-C9S\u0000\u001c/\u001f#G\u0010\u001fd\u000e'O\u0016\u001a>Cɐ";
      e[10] = "|\u0019";
      e[11] = "F\u000e/he0F\u000e84i?\\E8*i*[4js9";
      e[12] = "\u0002;gd2\u0018\t4v+S\u0016\u0002?rq";
      e[13] = "\u001bjHE9F[z\u0014V\u0001ӱ&)\u0019XdM\u001ayK\bd";
      e[14] = "k\bT/zN:\bVCӹ1>VT/~Vl\u0018\u0013*\u001c\b6Y\u0006!{Zx\u001e\u0003C";
      e[15] = "P'GA\u00076\u0002i\u0000De-\u000eR\u001eR\b+\"\u007f\u0002@eh\u0015}FB\u001e;\u0000o\u001a-\\`Wz\u001bJ\u000e.\u0010\u007fy";
      e[16] = "OO\\a9(\u001f\u001d\fa@o\u0018\u0007U~)h\u0012\u0005<=q*\u0019\u001d[o?m\u001c";
      e[17] = "eZM_aQ'D\u0013Q\fE_\u001dB\u001f`\u000b8O\fXeif\u0015MMn\u000e4[\nH\f";
      e[18] = "\\\u0004\u0003E#:\fVSEZk\u0016U\u0018\\!\u0006[_\u0002Yga\u000bP\r_Z";
      e[19] = "\u0007R@\u001fwcV\n\u0001D\u0019jV\u0015a\u0002~}V\u0013E\t\u0019<\nWU\u001a~nD\u0010Px 4\u0005\u0005[\u001frzB\u00009";
      e[20] = "e)&!\\\u00037ga$>\u000f;~d$_\u0002'\u0018$(C\u001b6|%)\u000e\u000e\\%s,GY;u|#Ad";
      e[21] = "\"mY\u0006r\u000bf+_\u0016\u0013ɡ\u001c)O\u0017~\rajC\u0017/`";
      e[22] = "TH \u000f[,\u0005\u0010aT5%\u0005\u000f4\u000eKJQBg\u0004W-\u0003\f \u00015sYM5\nR!\u0017\n0h";
      e[23] = "nyM'\u001eJ=l_{qk\u0010Bz\u0018HM<:Ic\u001bX.f";
      e[24] = "qH\u0013\u007fY\u00171XOla˂L\u000bBb\u0004\u001cp[\u00102\u0004";
      e[25] = "G b\u0010&Z\u00070>\u0003\u001eAzfzReE\u0015):\u0000l(E <\u0016sG\n`n\u001f\u001e";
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
               var12 = b(849130707050004L, 0L);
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
               var23 = b(849130707050004L, 0L);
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
               var23 = b(849130707050004L, 0L);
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
         if (var8 != 211 && var8 != 241 && var8 != 228 && var8 != 254) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("org/rusherhack/client/C_29F126" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
