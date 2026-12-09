package org.rusherhack.client.api.config;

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
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.local.LocalAccess;

public abstract class Configuration implements INamed {
   private final String Ԋ;
   public final ILogger logger;
   public static final Path CONFIG_DIRECTORY;
   public int loadPriority;
   private final File ɏ;
   private static boolean Ғ;
   private static final long a = C_D10D50.a(5043198629033266162L, 6611145811525102149L, MethodHandles.lookup().lookupClass()).a(4837351273452L);
   private static final String[] e;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final Object[] t = new Object[42];
   private static final String[] u = new String[42];

   public int getLoadPriority() {
      long var1 = a ^ 49323669286923L;
      return f<"i">(this, -5871386971425208426L, var1);
   }

   public void setLoadPriority(int var1) {
      long var2 = a ^ 112241719088779L;
      f<"ö">(this, var1, 5189534771240952086L, var2);
   }

   static {
      long var9 = a ^ 28590371614846L;
      a();
      f<"Ø">(false, 7994302064585604643L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "\u0013)hX<XöÁ;\u009bGÖgÂ0\u009d¬\u0093ÂÎCÌ¸\u0006'Ëï\u009fÿE4\u008d\u0013\u0096v®Ò`Æ£\u000bùä÷tú¾\u0083ªx, «Îc\u0004\u0014\u0081\u0098ß%¥\u0000½\u0010\u009a¡)Á\u0019³ZI}:;ö@J»\u0014\u0010z\u0093¯'Aáà~(±\u0092º=E/\\";
      int var6 = "\u0013)hX<XöÁ;\u009bGÖgÂ0\u009d¬\u0093ÂÎCÌ¸\u0006'Ëï\u009fÿE4\u008d\u0013\u0096v®Ò`Æ£\u000bùä÷tú¾\u0083ªx, «Îc\u0004\u0014\u0081\u0098ß%¥\u0000½\u0010\u009a¡)Á\u0019³ZI}:;ö@J»\u0014\u0010z\u0093¯'Aáà~(±\u0092º=E/\\"
         .length();
      char var3 = '@';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     e = var7;
                     f = new String[5];
                     CONFIG_DIRECTORY = f<"Ø">(7997947737074213244L, var9);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "6¬Ñõû»Ø<Æý¢Êõ`Û\u0087\u0010Í\u000bj3|Ã5\u0007?\u009a¥ÇÉ\u008d\u009f¥";
                  var6 = "6¬Ñõû»Ø<Æý¢Êõ`Û\u0087\u0010Í\u000bj3|Ã5\u0007?\u009a¥ÇÉ\u008d\u009f¥".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public File createTempFile() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/config/Configuration.a J
      // 003: ldc2_w 117485055086717
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5688956214378401375
      // 00b: lload 1
      // 00c: invokedynamic Ø (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w 5691662637699306978
      // 018: lload 1
      // 019: invokedynamic Ø (JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: sipush 4200
      // 021: ldc2_w 7003412472376861432
      // 024: lload 1
      // 025: lxor
      // 026: invokedynamic e (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w 5688707120322556721
      // 02e: lload 1
      // 02f: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w 5691470082124869526
      // 037: lload 1
      // 038: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 0
      // 03e: aconst_null
      // 03f: aload 0
      // 040: dup_x1
      // 041: ldc2_w 5691522478464381094
      // 044: lload 1
      // 045: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w 5692191950837889628
      // 04d: lload 1
      // 04e: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: pop
      // 054: sipush 16129
      // 057: ldc2_w 2564100447030218134
      // 05a: lload 1
      // 05b: lxor
      // 05c: invokedynamic e (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ldc2_w 5692227881790385786
      // 064: lload 1
      // 065: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: bipush 3
      // 06b: bipush 2
      // 06c: ishr
      // 06d: bipush 1
      // 06e: dup
      // 06f: pop2
      // 070: anewarray 233
      // 073: bipush 1
      // 074: dup
      // 075: pop2
      // 076: ldc2_w 5689021968082873344
      // 079: lload 1
      // 07a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w 5691522478464381094
      // 082: lload 1
      // 083: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: dup
      // 089: astore 5
      // 08b: ldc2_w 5689170976975319752
      // 08e: lload 1
      // 08f: invokedynamic Ü (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 5
      // 096: areturn
      // 097: astore 0
      // 098: aload 4
      // 09a: ldc2_w 5691979464912381847
      // 09d: lload 1
      // 09e: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: sipush 23322
      // 0a6: ldc2_w 710968389345700233
      // 0a9: lload 1
      // 0aa: lxor
      // 0ab: invokedynamic e (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w 5688707120322556721
      // 0b3: lload 1
      // 0b4: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: bipush 3
      // 0ba: bipush 1
      // 0bb: ishr
      // 0bc: dup
      // 0bd: dup
      // 0be: pop2
      // 0bf: anewarray 4
      // 0c2: bipush 1
      // 0c3: dup
      // 0c4: pop2
      // 0c5: dup
      // 0c6: bipush 3
      // 0c7: bipush 2
      // 0c8: ishr
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: aload 0
      // 0cd: aastore
      // 0ce: ldc2_w 5688329973956398235
      // 0d1: lload 1
      // 0d2: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aconst_null
      // 0d8: aload 3
      // 0d9: ifnull 10d
      // 0dc: ldc2_w 5691838008041953501
      // 0df: lload 1
      // 0e0: invokedynamic Ø (JJ)Z bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ifeq 103
      // 0e8: goto 0f5
      // 0eb: ldc2_w 5689044095576291701
      // 0ee: lload 1
      // 0ef: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: bipush 0
      // 0f6: goto 104
      // 0f9: ldc2_w 5689044095576291701
      // 0fc: lload 1
      // 0fd: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: bipush 1
      // 104: ldc2_w 5688784301247914828
      // 107: lload 1
      // 108: invokedynamic Ø (ZJJ)V bsm=org/rusherhack/client/api/config/Configuration.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: areturn
   }

   public Configuration(File var1) {
      long var2 = a ^ 104126694385191L;
      String[] var10001 = var1.getName().split(C_B3684F.ȭ(a<"e">(25995, 5674013678662918467L ^ var2)));
      int var10002 = 2 & 5;
      boolean var10004 = true;
      this(var10001[var10002], var1);
   }

   @Override
   public String getName() {
      long var1 = a ^ 64480069043119L;
      return f<"i">(this, -7120512035007873103L, var1);
   }

   public abstract void write(ISerializable<?> var1);

   public File getFile() {
      long var1 = a ^ 114643192795792L;
      return f<"i">(this, -8350665474041953247L, var1);
   }

   public abstract void read(ISerializable<?> var1);

   public Configuration(String var1, File var2) {
      long var3 = a ^ 26334587899470L;
      f<"Ø">(1207042355257856108L, var3);
      super();
      this.Ԋ = var1;
      this.ɏ = var2;
      this.logger = f<"Ø">(a<"e">(3959, 1900588121575613397L ^ var3) + var1, 1211138178968087910L, var3);

      try {
         if (!f<"Ø">(1210911584446056174L, var3)) {
            f<"Ø">(new String[3], 1210743146086997700L, var3);
         }
      } catch (class_151 var6) {
         throw f<"Ø">(var6, 1207235592000366406L, var3);
      }
   }

   public static void ͱ(boolean var0) {
      Ғ = var0;
   }

   public static boolean ӯ() {
      return Ғ;
   }

   public static boolean ĵ() {
      boolean var0 = ӯ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31848;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/config/Configuration", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         f[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/config/Configuration" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 39;
               case 2 -> 0;
               case 3 -> 8;
               case 4 -> 1;
               case 5 -> 3;
               case 6 -> 26;
               case 7 -> 12;
               case 8 -> 44;
               case 9 -> 24;
               case 10 -> 32;
               case 11 -> 21;
               case 12 -> 60;
               case 13 -> 23;
               case 14 -> 52;
               case 15 -> 16;
               case 16 -> 34;
               case 17 -> 37;
               case 18 -> 56;
               case 19 -> 28;
               case 20 -> 50;
               case 21 -> 47;
               case 22 -> 20;
               case 23 -> 30;
               case 24 -> 13;
               case 25 -> 29;
               case 26 -> 62;
               case 27 -> 48;
               case 28 -> 59;
               case 29 -> 54;
               case 30 -> 61;
               case 31 -> 43;
               case 32 -> 63;
               case 33 -> 2;
               case 34 -> 58;
               case 35 -> 49;
               case 36 -> 27;
               case 37 -> 31;
               case 38 -> 35;
               case 39 -> 57;
               case 40 -> 7;
               case 41 -> 53;
               case 42 -> 40;
               case 43 -> 46;
               case 44 -> 18;
               case 45 -> 25;
               case 46 -> 33;
               case 47 -> 51;
               case 48 -> 4;
               case 49 -> 55;
               case 50 -> 19;
               case 51 -> 11;
               case 52 -> 41;
               case 53 -> 36;
               case 54 -> 15;
               case 55 -> 17;
               case 56 -> 14;
               case 57 -> 10;
               case 58 -> 38;
               case 59 -> 42;
               case 60 -> 6;
               case 61 -> 22;
               case 62 -> 5;
               default -> 45;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      t[0] = "V)C7k=J3Akq)Z0\nzu!\\5P7x8PuQp7\rU>I|w<q:J}u-K\u0019Ej|";
      t[1] = "\tZA\rP\u000f|zJ\u0002A@\u0001bY\u0005H\ti";
      t[2] = void.class;
      u[2] = "java/lang/Void";
      t[3] = "*dnpzD6~l,`P&}'=gC 8z;|E,xnp[T1b`0o";
      t[4] = boolean.class;
      u[4] = "java/lang/Boolean";
      t[5] = "tP%\u0011S\u0012hJ'MI\u0006xIl\\M\u000e~L6\u0011@\u0017r\f\u0010JR\u000f~P\n^B\fZr\u000b";
      t[6] = "Y0AL6QR?P\u0003KIA8YJ";
      t[7] = "G-hA.8[7j\u001d4,K4!\f3?Mqc\u0000;*A1hA\u0015\u0001G8h\n.";
      t[8] = "|rH,\u00153\tRC#\u0004|tJP$\r5\u001c";
      t[9] = "jJT\u0017a]vPVK{IfS\u001dZ\u007fA`VG\u0017rXl\u0016PV}Nl_\u001dz|FcQTLaIqQ\\W";
      t[10] = "qNxV%\u001azAi\u0019N\u000exJ~Cb\u0019u";
      t[11] = "A]\u0003\ti2D\u00123\u0001+>";
      t[12] = ":^ *L\u0001&D\"vV\u00156GigR\u001d0B3*W\u0019%@iv[\u001a1I5*ɓ";
      t[13] = "@PiV!>C^1Qf<O\u001fOV{8";
      t[14] = "\u0004+tn\u0006&\u0007%,iA$\u000bdDfD-\u001d";
      t[15] = "lqFMA_\u0019SEC\u0019X^QI\u0002VJCOENBJR\u0013jE[[vIX^^\\BII\u0017";
      t[16] = "\u0017>A#X1\u000b$C\u007fB%\u001b'\bnF-\u001d\"R#C)\b \bÌ";
      t[17] = "XG\u0003AS6D]\u0001\u001dI\"T^J\fN1R\u001b\b\u0000F$^[\u0003Ah\u000fXR";
      t[18] = "5uQ\u0004Mv@UZ\u000b\\9![Q\u0000XcU";
      t[19] = int.class;
      u[19] = "java/lang/Integer";
      t[20] = "\u0002x*n!\u0005\tw;!@\u000b\u0002|?{";
      t[21] = "mB\r(/<<^SVԛF`QV-0vdLQhV|d\\E46x;JYV";
      t[22] = "k*\u0015\u0004P\u0015*9\u001bN2ɗ[uJC\b\u000f y\u0012X\brg)U\u0006O\tkqN\u00062";
      t[23] = "H_3\f\u0001UH\rx\u0004mN\u001b\u0003)\u0011\u0016+CQ2U\u001dP\u001c\u0001(Um";
      t[24] = "\u0012Eg\u007fG/I\u0000|?+ώ(E =\u0015eS\u001ap'\u0015\u0015";
      t[25] = "\u0000\u001f@gsCEDCi\u001a\u0010V\u00011i|\u0011Z\u0012\"gf\u001f;L\u001ev}A\u000b\r\u0016n{\u007f";
      t[26] = "kNXl#\u001f(Z\u0001l\u001bA2_\u000b}a%h\t\u0018m#B$L\u001ca";
      t[27] = "s\\y\u001c6>6\u0007z\u0012_i2S*\t2F/Q,\u0018%\u0002t^<O\"yx\u0006'O_?qB>M8s4F2u";
      t[28] = "e(`.f\t$ x(XE3\u0002y-59d|c.4Gd.(&X";
      t[29] = "j*(g&\u0003+\"0a\u0018I657df^[r0\u007f\"N ~hd\"3j*(g&\u0003+\"0a\u0018";
      t[30] = "!5b[N&dnaU'uw+\u0000[[z\u001af<J@$*'4RF\u001a";
      t[31] = "\u0016XZT\u001f0UL\u0003T'Ԉ(\u001a\u0006W\u001dwS\u0016^L\u001d";
      t[32] = "*\b(yL\u00079K'a5\u00109T\"aX'.\\3ST\u001f.9zyM\u001c}\t;qU\u001aC\u0005+b\u000f\u00068\tsy\u000f{\u007fY4'H\u0000s\u0001/'5\u0012\"\u0007)#W\u0014z\t;\u001d\u0004\u001f;^u-E\u0017#XK";
      t[33] = "\u001eu@7.pOi\u001eI\u0097\n\u0013f\u001b21:\u0017{\u001cwW";
      t[34] = "X,a]\u0012GX~*U~U\u0005xwF\u0013~\u000eQj[\u00029R%fB\u001cYVzp^~";
      t[35] = "gD,eY:$PueaiY\u0005tbZnb\u0003zw\u001d\u0000f^k\"\u000f;`P~ea";
      t[36] = "\u0018\u001b,,(dK\u0010+pGӠr^(l}k\tRpw}\u0016N\u00027):mBZ,)G";
      t[37] = "(\u0015K?F\u0002k\u0001\u0012?~́\u0016PI9@Hm\u000f\u0019#@8,R\u000b;\u001cX(\r\u001d'~";
      t[38] = "\u007fdHC\u001fJ<p\u0011C'\u0014&s\u0018g]\u0011&`\u0015CVp-`\u001d\u0005BN/j\u001b\u0007";
      t[39] = "`\u001eF\u001a5\u001f;[]ZYǁZ\u001e\u0001XgU!AQBg%`\u001cCZ;EdCUFY";
      t[40] = "z\"\\27\u001c96\u00052\u000fɡDlP5hJ:l\u0002~`";
      t[41] = "+rgN)Z.=fSOT(w`5sK>7{N\u007f\u0013%7\u0006^0V&paE0B'\r<\f3S#m8S%OA";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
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
               var12 = b(1428582016747626L, 0L);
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1428582016747626L, 0L);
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
                     t[var4] = var19;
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
               var23 = b(1428582016747626L, 0L);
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
         if (var8 != 'i' && var8 != 246 && var8 != 'r' && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 216) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/config/Configuration" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
