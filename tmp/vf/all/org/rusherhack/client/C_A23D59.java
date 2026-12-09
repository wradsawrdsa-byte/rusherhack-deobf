package org.rusherhack.client;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_A23D59 {
   private static boolean Ǧ;
   public static final Map<String, String> Ġ;
   public static final Map<String, String> ů;
   public static final File ϣ;
   public static final Map<String, String> ė;
   private static final List<Runnable> ǔ;
   private static final File Ń;
   private static File Г;
   private static final long a = C_D10D50.a(4657191233974120315L, 7089005340164258216L, MethodHandles.lookup().lookupClass()).a(273398893895670L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[80];
   private static final String[] f = new String[80];

   private static void ж(File var0) {
      long var1 = a ^ 76878275764686L;
      boolean var3 = b<"à">(6804117578756356641L, var1);
      File var6 = var0;

      try {
         FileInputStream var4 = new FileInputStream(var6);

         FileInputStream var19;
         try {
            BufferedReader var5 = new BufferedReader(new InputStreamReader(var4));

            label65: {
               try {
                  b<"à">(var5, new C_B1DB53(), 6806272387086172362L, var1);
                  int var22 = 5 >> 2;
                  b<"ª">((boolean)(5 >> 2), 6802804220632434716L, var1);
                  Iterator var15 = b<"a">(b<"Ï">(6802755496332788239L, var1), 6803490689523590745L, var1);

                  while (b<"a">(var15, 6803222740925614822L, var1)) {
                     Runnable var18 = (Runnable)b<"a">(var15, 6804086656931859819L, var1);

                     try {
                        b<"a">(var18, 6806491216399419840L, var1);
                        if (var3) {
                           break label65;
                        }
                     } catch (Throwable var10) {
                        throw b<"à">(var10, 6803291659439674020L, var1);
                     }
                  }
               } catch (Throwable var11) {
                  label51: {
                     try {
                        b<"a">(var5, 6806098620163269961L, var1);
                     } catch (Throwable var9) {
                        var17 = var9;
                        break label51;
                     }

                     var17 = var11;
                     if (!var3) {
                        throw var11;
                     }
                  }

                  Throwable var7 = var17;
                  b<"a">(var11, var7, 6806180827919485777L, var1);
                  throw var11;
               }

               b<"a">(var5, 6806098620163269961L, var1);
            }

            var19 = var4;
         } catch (Throwable var12) {
            label43: {
               try {
                  b<"a">(var4, 6807094562330528973L, var1);
               } catch (Throwable var8) {
                  var16 = var8;
                  break label43;
               }

               var16 = var12;
               if (!var3) {
                  throw var12;
               }
            }

            Throwable var14 = var16;
            b<"a">(var12, var14, 6806180827919485777L, var1);
            throw var12;
         }

         b<"a">(var19, 6807094562330528973L, var1);
      } catch (Throwable var13) {
         Logger var10000 = b<"Ï">(6803608125569134753L, var1);
         short var10001 = 1306;
         long var10002 = 9060392710199269857L ^ var1;
         String var20 = b<"à">("<enc:16e483d9>", 6806798670664017861L, var1);
         int var10004 = 5 >> 2;
         Object[] var21 = new Object[5 >> 2];
         int var23 = 1;
         var23 = 3 ^ 3;
         boolean var10006 = true;
         var21[var23] = var13;
         b<"a">(var10000, var20, var21, 6807016269520797087L, var1);
      }
   }

   static {
      long var9 = a ^ 45894038464035L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "ßéwÉè\u0082\u001d\u00115N\u0001w6ýl\u001cøV6)ðîBc\u0096°s\u001c±³í\u00028>yò¾UT\u0093hJA2¹©<7>SÇ\u000e\u0084@ö\u000fÙ^;\u0014ãFâ;;=í\u00ad\u0015Ü\u0090l\u001ffºo©ÚØ\u0085\u0084DAõ\u008f\u0084ëxÔ8«lJ\u008cj»v0ä7¶!5ÊSZ#Ô\tå°f\u0088½F\u001dc ó¼ «Í\u0087\u009b3ü.ü¶\u009cjc\u008dÍõòËý·\u00975à\u0010£\u0086@\u0081zp\t\u0085_{öJe;Ö\u0010ÕNkC\u0001±ÂßØE\u0082Zqä\u0080°.\u001c°x^oSqÇý¥;\bÊ®\u0088À¼'ýf¿ÆÞc\u001b\u0018Ö(\u0013¥\u0006øÉ/H?6þç°\u009cÁA¸µØ´\u001f7FA\nj\u0082\u001d\u0015·\u0086µ¸\u0010ÜT/Å¥\u0082i0Õ\u0098ã|\u0097hV\u0001FDìÍ\u0095Ô]«\tM\bí\u0089´\u0012K¾ªïø9Ê?B¼ñ\u009a<lº8{{n\u0015\u009f¾ôÜ´\u000fV\fÍ×\u0018²Õ\nð¨5\u000e¯SÉnMoA»\n\u001e\u001b.¬þÎf¨\u009fj\u0013\u0089\u0086\u0007ñ&NSÁ¼Øå\u0013R,";
      int var6 = "ßéwÉè\u0082\u001d\u00115N\u0001w6ýl\u001cøV6)ðîBc\u0096°s\u001c±³í\u00028>yò¾UT\u0093hJA2¹©<7>SÇ\u000e\u0084@ö\u000fÙ^;\u0014ãFâ;;=í\u00ad\u0015Ü\u0090l\u001ffºo©ÚØ\u0085\u0084DAõ\u008f\u0084ëxÔ8«lJ\u008cj»v0ä7¶!5ÊSZ#Ô\tå°f\u0088½F\u001dc ó¼ «Í\u0087\u009b3ü.ü¶\u009cjc\u008dÍõòËý·\u00975à\u0010£\u0086@\u0081zp\t\u0085_{öJe;Ö\u0010ÕNkC\u0001±ÂßØE\u0082Zqä\u0080°.\u001c°x^oSqÇý¥;\bÊ®\u0088À¼'ýf¿ÆÞc\u001b\u0018Ö(\u0013¥\u0006øÉ/H?6þç°\u009cÁA¸µØ´\u001f7FA\nj\u0082\u001d\u0015·\u0086µ¸\u0010ÜT/Å¥\u0082i0Õ\u0098ã|\u0097hV\u0001FDìÍ\u0095Ô]«\tM\bí\u0089´\u0012K¾ªïø9Ê?B¼ñ\u009a<lº8{{n\u0015\u009f¾ôÜ´\u000fV\fÍ×\u0018²Õ\nð¨5\u000e¯SÉnMoA»\n\u001e\u001b.¬þÎf¨\u009fj\u0013\u0089\u0086\u0007ñ&NSÁ¼Øå\u0013R,"
         .length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[8];
                     File var23 = b<"Ï">(1839235912989857444L, var9);
                     short var26 = 10833;
                     long var10004 = 8731751674049802560L ^ var9;
                     ϣ = new File(var23, b<"à">("E~EwC", 1845340075887091752L, var9));
                     File var24 = b<"Ï">(1844657900382885856L, var9);
                     short var27 = 30940;
                     var10004 = 6321253667581125579L ^ var9;
                     Ń = new File(var24, b<"à">("5T(E1[?F", 1837727183672189082L, var9));
                     b<"ª">(null, 1837800850149098273L, var9);
                     int var15 = 3 >> 2;
                     boolean var25 = true;
                     b<"ª">((boolean)var15, 1838882840052125681L, var9);
                     ǔ = new ArrayList<>();
                     ė = new HashMap<>();
                     Ġ = new HashMap<>();
                     ů = new HashMap<>();
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "¬>/¶±Û]\u0098\u0096CI\u009a\u001a\u00adÒ¨8/ãÍ\u008e°ÌZb\u001c\u0000þÔqÇÌæ\u0090ÿ\u0004§{\u0083¯Ê\u0098aâ\u0087\u0089¤ä« U\u0087\u00adÛì3$\u0011N¼!æ5# ¸ÿ\u0092OÆ¤ø4";
                  var6 = "¬>/¶±Û]\u0098\u0096CI\u009a\u001a\u00adÒ¨8/ãÍ\u008e°ÌZb\u001c\u0000þÔqÇÌæ\u0090ÿ\u0004§{\u0083¯Ê\u0098aâ\u0087\u0089¤ä« U\u0087\u00adÛì3$\u0011N¼!æ5# ¸ÿ\u0092OÆ¤ø4"
                     .length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public static void Մ(Runnable param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_A23D59.a J
      // 03: ldc2_w 14868497483527
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -530131382918849590
      // 0b: lload 1
      // 0c: invokedynamic à (JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: ldc2_w -531105849901273387
      // 15: lload 1
      // 16: invokedynamic Ï (JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 3
      // 1c: ifeq 57
      // 1f: ifeq 44
      // 22: goto 2f
      // 25: ldc2_w -530459564108925843
      // 28: lload 1
      // 29: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 0
      // 30: ldc2_w -523319307814408439
      // 33: lload 1
      // 34: invokedynamic a (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: return
      // 3a: ldc2_w -530459564108925843
      // 3d: lload 1
      // 3e: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: ldc2_w -531013012059642682
      // 47: lload 1
      // 48: invokedynamic Ï (JJ)Ljava/util/List; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: aload 0
      // 4e: ldc2_w -522838918177388545
      // 51: lload 1
      // 52: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: pop
      // 58: return
   }

   public static void ʜ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_A23D59.a J
      // 003: ldc2_w 33364790645345
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w -5925079547795968177
      // 00b: lload 0
      // 00c: invokedynamic Ï (JJ)Ljava/util/Map; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: ldc2_w -5925624027170485557
      // 014: lload 0
      // 015: invokedynamic a (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: ldc2_w -5926086952000648818
      // 01d: lload 0
      // 01e: invokedynamic à (JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ldc2_w -5919238020378204596
      // 026: lload 0
      // 027: invokedynamic Ï (JJ)Ljava/util/Map; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w -5925624027170485557
      // 02f: lload 0
      // 030: invokedynamic a (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: istore 2
      // 036: ldc2_w -5925431731227420397
      // 039: lload 0
      // 03a: invokedynamic Ï (JJ)Ljava/util/Map; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w -5925624027170485557
      // 042: lload 0
      // 043: invokedynamic a (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: bipush 2
      // 049: bipush 5
      // 04a: iand
      // 04b: bipush 1
      // 04c: dup
      // 04d: pop2
      // 04e: ldc2_w -5924711987148948557
      // 051: lload 0
      // 052: invokedynamic ª (ZJJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w -5919896243275887334
      // 05a: lload 0
      // 05b: invokedynamic Ï (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w -5926283548228988320
      // 063: lload 0
      // 064: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -5919625887637256858
      // 06c: lload 0
      // 06d: invokedynamic à (JJ)Lnet/minecraft/class_6489; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w -5924568824414738850
      // 075: lload 0
      // 076: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: astore 3
      // 07c: new java/io/File
      // 07f: dup
      // 080: ldc2_w -5919896243275887334
      // 083: lload 0
      // 084: invokedynamic Ï (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 3
      // 08a: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 08d: dup
      // 08e: astore 4
      // 090: ldc2_w -5926283548228988320
      // 093: lload 0
      // 094: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: sipush 26911
      // 09c: ldc2_w 3323335714274100815
      // 09f: lload 0
      // 0a0: lxor
      // 0a1: pop2
      // 0a2: pop
      // 0a3: ldc_w "<enc:3596c09d>"
      // 0a6: ldc2_w -5919488165006519190
      // 0a9: lload 0
      // 0aa: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: pop
      // 0b0: new java/io/File
      // 0b3: dup
      // 0b4: aload 4
      // 0b6: sipush 4764
      // 0b9: ldc2_w 1230011843461823950
      // 0bc: lload 0
      // 0bd: lxor
      // 0be: pop2
      // 0bf: pop
      // 0c0: ldc_w "<enc:da1382f>"
      // 0c3: ldc2_w -5925931413055564584
      // 0c6: lload 0
      // 0c7: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0cf: ldc2_w -5925864342054570141
      // 0d2: lload 0
      // 0d3: invokedynamic ª (Ljava/io/File;JJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: pop2
      // 0d9: ldc2_w -5925864342054570141
      // 0dc: lload 0
      // 0dd: invokedynamic Ï (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: iload 2
      // 0e3: ifne 123
      // 0e6: ldc2_w -5919517001300625946
      // 0e9: lload 0
      // 0ea: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ifne 11a
      // 0f2: goto 0ff
      // 0f5: ldc2_w -5925191145563332341
      // 0f8: lload 0
      // 0f9: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 3
      // 100: invokedynamic run (Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_A23D59.lambda$init$0 (Ljava/lang/String;)V, ()V ]
      // 105: ldc2_w -5919312369209133026
      // 108: lload 0
      // 109: invokedynamic à (Ljava/lang/Object;JJ)Ljava/util/concurrent/Future; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: pop
      // 10f: return
      // 110: ldc2_w -5925191145563332341
      // 113: lload 0
      // 114: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: ldc2_w -5925864342054570141
      // 11d: lload 0
      // 11e: invokedynamic Ï (JJ)Ljava/io/File; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -5925295038172655663
      // 126: lload 0
      // 127: invokedynamic à (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: iload 2
      // 12d: ifeq 161
      // 130: ldc2_w -5924495728808861238
      // 133: lload 0
      // 134: invokedynamic à (JJ)Z bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ifeq 157
      // 13c: goto 149
      // 13f: ldc2_w -5925191145563332341
      // 142: lload 0
      // 143: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: bipush 0
      // 14a: goto 158
      // 14d: ldc2_w -5925191145563332341
      // 150: lload 0
      // 151: invokedynamic à (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: bipush 1
      // 158: ldc2_w -5925037678037782350
      // 15b: lload 0
      // 15c: invokedynamic à (ZJJ)V bsm=org/rusherhack/client/C_A23D59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: return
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 669;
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
            throw new RuntimeException("org/rusherhack/client/C_A23D59", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_A23D59" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 23;
               case 1 -> 26;
               case 2 -> 60;
               case 3 -> 6;
               case 4 -> 18;
               case 5 -> 27;
               case 6 -> 16;
               case 7 -> 59;
               case 8 -> 0;
               case 9 -> 37;
               case 10 -> 53;
               case 11 -> 9;
               case 12 -> 11;
               case 13 -> 15;
               case 14 -> 24;
               case 15 -> 47;
               case 16 -> 44;
               case 17 -> 13;
               case 18 -> 48;
               case 19 -> 5;
               case 20 -> 62;
               case 21 -> 33;
               case 22 -> 35;
               case 23 -> 3;
               case 24 -> 21;
               case 25 -> 20;
               case 26 -> 56;
               case 27 -> 45;
               case 28 -> 38;
               case 29 -> 41;
               case 30 -> 51;
               case 31 -> 63;
               case 32 -> 14;
               case 33 -> 29;
               case 34 -> 54;
               case 35 -> 12;
               case 36 -> 22;
               case 37 -> 2;
               case 38 -> 61;
               case 39 -> 8;
               case 40 -> 57;
               case 41 -> 39;
               case 42 -> 34;
               case 43 -> 17;
               case 44 -> 49;
               case 45 -> 25;
               case 46 -> 19;
               case 47 -> 43;
               case 48 -> 30;
               case 49 -> 4;
               case 50 -> 7;
               case 51 -> 10;
               case 52 -> 55;
               case 53 -> 40;
               case 54 -> 52;
               case 55 -> 32;
               case 56 -> 58;
               case 57 -> 28;
               case 58 -> 36;
               case 59 -> 1;
               case 60 -> 50;
               case 61 -> 46;
               case 62 -> 42;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\"\u001f:H5B>\u00058\u0014/V.\u0006s\u0005+^(\u0003)H.Z=\u0001s\u0014\"Y)\b/Hզ";
      e[1] = "\b\u0002\bC\u0003%\u0003\r\u0019\f~=\u0010\n\u0010E";
      e[2] = "\u0001Cx^BB\u001dYz\u0002XV\rZ1\u0013\\^\u000b_k^YZ\u001e]1ϙ";
      e[3] = "@1Fj}\u001c\\+D6g\bL(\u000f'c\u0000J-Ujħ";
      e[4] = " \u0010\u007fWlD%_O_.H";
      e[5] = ";6'\t77',%U-#7/nD)+1*4\tК";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "f=0Xg8z'2\u0004},j$y\u0015z?la$\u0013a9`!0XF(};>\u0018r";
      e[8] = "h\u0002/\u000ed\u0012t\u0018-R~\u0006d\u001bfCz\u000eb\u001e<\u000eǉ";
      e[9] = "\u001e\u001eS=*I\u001e\u001eDa&F\u0004UD\u007f&S\u0003$\u0016&r";
      e[10] = "K6I[yDK6^\u0007uKQ}^\u0019u^V\f\u000bA,\u0014";
      e[11] = "#*\"\u001fnM=\"8P\rY9";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "( \u001b2\u0000g4:\u0019n\u001as$9R\u007f\u001e{\"<\b2Ħ";
      e[14] = "\u007f\u0010\u0007O_Dt\u001f\u0016\u0000#]{\u001f\u0010L\u001dM";
      e[15] = "\u0001\u0001K6*\b\u001f\tQyg\u0012\u0005\u0003H%v\u0018\u0005\u0014\u0013\u0011q\t\u001e\u0012X";
      e[16] = "\u0018\\f(N\u001d\u0013Swg4\u0019\u0000Rg(\u0002\u001d\u0017";
      e[17] = "E\u001f*U=aJ\nr\\g{_P\u0014@g\u007f}\u001b/D|a\\\u001bxv|kV6=ZwcJ\f/";
      e[18] = "\u001dpn\u000fuc\u001e~6\b2a\u0012?H\u000f/e";
      e[19] = ";m\u000bK`<NO\bE8;\tM\u0004\u0004Y-\u0005O.Zb4\u000fOZ";
      e[20] = "\u001dJ\bK\n\"\u0012_PBP8\u0007\u00056^P<%N\rZK\"\u0004NZhK(\u000ec\u001fD@ \u0012Y";
      e[21] = "\u0005%YI#,\u0006+\u0001Nd.\nj|\\l,\u000b%]LB2\n*`Xy+\u0000*";
      e[22] = "O\u0015/\u0017@3@\u0000w#<\u0014";
      e[23] = "L 2KX\"P:0\u0017B6@9{\u0006E%F|9\nM0J<2Kf8D50\u0017";
      e[24] = "$\u001b{\u00040\u00018\u0001yX*\u0015(\u00022I.\u001d.\u0007h\u0004#\u0004\"Gi^+\u00188GKO !?\u0000pY";
      e[25] = "gGI3\r^hR\u0011:WD}\bw&W@_CL\"L^~C";
      e[26] = "PE\\\u0003k\u0006[JML\n\bPAI\u0016";
      e[27] = "@I?\u0016>\u0003\\S=J$\u0017LPv[#\u0004J\u00154W+\u0011FU?\u0016\u0005:@\\";
      e[28] = "FCr|l%3cys}jRmrxy0&";
      e[29] = "RS\u001d]F\u0019L[\u0007\u0012$\u0005KF";
      e[30] = " d\u0013~ifUD\u0018qx)4J\u0013z|s@";
      e[31] = "vbc;wMs-\\4)QhPa(<Eq";
      e[32] = "7lKzb_)dQ5\u0005^8\u007f\\o#X";
      e[33] = "T\u0004J9\u0003:QK~-K5[\u0017Y<\u007f6_\u0001Y*";
      e[34] = "/$R\u0015Jw3>PIPc#=\u001bU]vn0TYJk#;V\u0015Uc0&\\U_,23T_]pn \u0007\u0015lk./c\t~c#\"ZIA";
      e[35] = "%\u000brd\u0010&9\u0011p8\n2)\u0012;$\u0007'd\u001ft(\u0010:)\u0014vd\u000f2:\t|$\u0005}8\u001ct.\u0007!d\u000f'd6:$\u0000C#\u0011:>\u0016g";
      e[36] = "8$au7k<2m(Kh<\u0016=s&\u000f9$3,9u-76&Kc8'3/6t>26\u0017'qk#lq5})c\\";
      e[37] = "ioY\u001f&\u001e?g\rMZ;]\u0017o?Z\n><^\u000e \\6h\f";
      e[38] = "|W>z\u0012)8G75{q$T:\u007f\u0000\u0014{\b1~\u001a(?Z5u{";
      e[39] = "?Dz5\u000e!>O.3s0+D*v\u001e[h\u0017r{\u0012!aI#0s5<\u0010|w\t47Dz\n";
      e[40] = ",:R0(`z2\u0006bTQ\u0018Nq\u0001\u0019\u001a,:R0(`z2\u0006b";
      e[41] = "+{0\f$/t#iXMȹ\u0016#a\u000b6**g3\u000f=K";
      e[42] = "HdD^hK\u0017<\u001d\n\u0001Œu<\u0015YzNIxG]q/";
      e[43] = "xC\u0018(\u0002a\u007f\u0010\u001f\u0012ƌ\u000exBWc\u0001tq\u001c\u0006(`7\u007fM\u0017s\u001a>!\u001c\\\u0012";
      e[44] = "\u0005JKK\tXR\u0015IKqѼ?\u0014]D\u000e\u000e\u0002PMMA";
      e[45] = "$'\\\u001b2D04Y\u0011@B(\u0015RD->t4V_)\u00030$_\u0010@";
      e[46] = "\u0019\u0010;|\u001dk\u0015\u000e~ }5\u0011\u001a<@\u001chA\u0013$?\u0005\"\fQ@";
      e[47] = "\u001dxvdA\u0010K\u007fse:\u0004I)qg:_Ozd}D\u0006H=e\u001d";
      e[48] = "5~)Z85lx:P_դ\u000e\u007f\"\u0013\"/tv)\b1";
      e[49] = "{#}\u0002fl\"%n\b\u0001˹@wkW~x}3{^1";
      e[50] = "IL)\u0019H\u001d\u001e\u0013+\u00190Ņs\u0019l\u001dIY\fOk\u0018H";
      e[51] = "jk\u001a*\u0002)z \u001f <.h}\u0013\u0015Q)_v\u0006'Q.y\u001b\u00117\u0005jxa\u0010<Ql\u0005w\u0001cGece\r!\u0007Ue|\u001f6P/w`\u000f*<";
      e[52] = "\u0006\u0002:`N$Q]8`6Х<\\,oIr\u0001\u0018<f\u0006\u001b\f\u0005}vVeU\u0002:w6";
      e[53] = "oob0\u001c!80`0dwU`*j\u001e&.{~\"\u0006\u001e?;+ \\e$oc8d";
      e[54] = "?;m\u001b5P1\"t\u0013RA 1k\u0016.G&\\t\u0005)\u001c<dx\u001bl@\\";
      e[55] = ":\u0002m\u000f#bm]o\u000f[ł\u0000W(\u000b\"&\u007f\u0001/\u000e#";
      e[56] = "]lM-@\u000b\u00017J}\"Ɔ`l\u0005.Y\u0003\\(W*RbP2\u000b8B\u001c\t5L9\"";
      e[57] = "se\f:=vay\u001c&Qftn\u001dV07.{\b))}c9l";
      e[58] = "&Q\u0005Hp@*O@\u0014\u0010\u0018*P8\u0019`\u0004C\u0017N\u001ek\u0019\u007fS\u001c\u001a`x";
      e[59] = "\f\u001cu\u001fS_\u001c\u0017w\u00118]\u0007\u000fmn\u0001\u001c_\u0004j\u0014\bB\u000eO\u000b\n\u0002I\u0014\r4TGR\u0011u;\f\u0006^\u000e\u000bb\u000bA_n";
      e[60] = "C\u0017IO\\L\u0014HKO$ƝyN\u0000O_\u0012E\nRKT";
      e[61] = "dT\nX\u007f\b3\u000b\bX\u0007ǫ^R\u0014NcP.\\\rWk";
      e[62] = "\u0014NKrE[E\u0014@cx\fL\u0014AED_\u0011L9+FVZ\u0010C\"\u0018\u0007\u0011q";
      e[63] = "Ja\u007fF\u0016\u0007\u0016:x\u0016tկwa7E\u000f\u000fK%eA\u0004n";
      e[64] = "\u000f\u0005\u0003~q6\u001f\u000e\u0001p\u001a&\u0017\u0016\u001au\u001arS]\fn`{\r\fG\u000f~q\u0006\u0016\u00050 4\u001d\u0013}?xu\u0011\f\u0003f\u007f2\u0010l";
      e[65] = "KN_}Nx\u001c\u0011]}6Čq\u0010IrI.LTY{\u0006";
      e[66] = "qt\u001c\u0017\u001f;\u007fm\u0005\u001fx\"~\u007f`\u0012Cvkw\u001f\u000b\t;)\u0013\\C\u00120s/\u0018\u0011\u0016;\u0012";
      e[67] = "\u0015\u0000_\u0019\u0003\u001d\u0018\u001bE\u0019c\u0013\u0015\u001fZ\u0013cH\u0013F]\u001e\u001d\u0011\u0014\u0001\\~";
      e[68] = "(9^6\u0006\u0003l)WyoBt\u000eR5\u000f>x*Tr\u001dDl9Qxo";
      e[69] = "LU?_&H\u0013E.G\u001b\u001d\u001fC<@w/K\u0001b\u0018 xM\u0000.G&D\u001cZ%V\u001b";
      e[70] = "5<\u001b\u001ev q,\u0012Q\u001fp~2\u0005\u001dd\u001d2c\u0014\u001a~!v1\u0010\u0011\u001f";
      e[71] = "\u0011,\n-\t\\UkO/4>(lIqE\u0002Re\u0017 \u000ec\u0011kF1U\u0019\u00185\u0017z4";
      e[72] = "\u0011=\u000e\u00130CG5ZALe%Y\"5\u0005e2S).\rb#E\"1LWFn\t\u00026\u0001N:[";
      e[73] = "\u0014\u0012\u0011kv\\I\u000bTo\rĎ%\u001d\u0004:i\\\u001f\u001f\u000f,28L\u0004W*hQ[\u0014Y,\r";
      e[74] = "\u001c\u001b\u0019n\u000e\\KD\u001bnvŋ&N\\j\u000f\u0018Y\u0018[o\u000e";
      e[75] = "%\u001d\u001d#D\u0012'\u0016\u000bx R1\u0017qwB\u00160\u0011\u000f.EQ1q";
      e[76] = "sySO\u001aEh-\u001bW\"Wu$8HZFc%\u0018NOR\u0019\"R\u0005X\u0006b9\u0006M@>)*]IB@p-\u001aH\"";
      e[77] = "%\u001e\u0004\b-8\u007f\u001e\u000bZ]n$\t\u001a\u000b]5\"P\u001d\u0006#l%\u0017\u001cf";
      e[78] = "ft}g{n1+\u007fg\u0003κ\\*kh|8an{a3";
      e[79] = "\u0014C\u0000\ba\u0018CW\u0002L\u0007\t\u0013F\u001f\u000e\u0007\u0012\u0002X\u0010\u0002:H\u0002WBr`\rI[BN=\u001c\r^~BeI\u000e]\u0000\u001bb\u000e\u000f=";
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
               var12 = b(1836992291664135L, 0L);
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
               var23 = b(1836992291664135L, 0L);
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
               var23 = b(1836992291664135L, 0L);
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
         if (var8 != 's' && var8 != 'g' && var8 != 207 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("org/rusherhack/client/C_A23D59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
